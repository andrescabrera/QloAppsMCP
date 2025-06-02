package com.vzla.travel.pms.qloapps.mcp.service.impl

import com.vzla.travel.pms.qloapps.mcp.model.api.request.AddressCreationRequest
import com.vzla.travel.pms.qloapps.mcp.model.flow.BookingRequest
import com.vzla.travel.pms.qloapps.mcp.model.api.request.CartBookingRequest
import com.vzla.travel.pms.qloapps.mcp.model.api.request.CartCreationRequest
import com.vzla.travel.pms.qloapps.mcp.model.api.request.CustomerCreationRequest
import com.vzla.travel.pms.qloapps.mcp.model.api.request.OrderFinalizationRequest
import com.vzla.travel.pms.qloapps.mcp.model.api.request.RoomAvailabilityRequest
import com.vzla.travel.pms.qloapps.mcp.model.api.response.BookingResponse
import com.vzla.travel.pms.qloapps.mcp.service.QloAppsAddressService
import com.vzla.travel.pms.qloapps.mcp.service.QloAppsAvailabilityService
import com.vzla.travel.pms.qloapps.mcp.service.QloAppsBookingService
import com.vzla.travel.pms.qloapps.mcp.service.QloAppsCartBookingService
import com.vzla.travel.pms.qloapps.mcp.service.QloAppsCartService
import com.vzla.travel.pms.qloapps.mcp.service.QloAppsCustomerService
import com.vzla.travel.pms.qloapps.mcp.service.QloAppsOrderService
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import reactor.core.publisher.Mono
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.UUID

private val logger: Logger = LoggerFactory.getLogger(QloAppsBookingFlowServiceImpl::class.java)

@Service
class QloAppsBookingFlowServiceImpl(
    private val availabilityService: QloAppsAvailabilityService,
    private val customerService: QloAppsCustomerService,
    private val addressService: QloAppsAddressService,
    private val cartService: QloAppsCartService,
    private val cartBookingService: QloAppsCartBookingService,
    private val orderService: QloAppsOrderService
) : QloAppsBookingService {

    override fun executeBookingFlow(bookingRequest: BookingRequest): Mono<BookingResponse> {
        // Format dates for QloApps API
        val dateFromStr = bookingRequest.dateFrom.format(DateTimeFormatter.ISO_LOCAL_DATE)
        val dateToStr = bookingRequest.dateTo.format(DateTimeFormatter.ISO_LOCAL_DATE)

        // 1. Check Room Type Availability
        return availabilityService.checkRoomAvailability(
            RoomAvailabilityRequest(
                hotelAri = RoomAvailabilityRequest.HotelAri(
                    idHotel = bookingRequest.hotelId,
                    dateFrom = dateFromStr,
                    dateTo = dateToStr,
                    getAvailableRooms = 1,
                    getBookedRooms = 1,
                    getPartialAvailableRooms = 1,
                    getUnavailableRooms = 1,
                    dateWiseBreakdown = 1,
                    associations = RoomAvailabilityRequest.Associations(
                        roomOccupancies = RoomAvailabilityRequest.RoomOccupancies(
                            roomOccupancy = RoomAvailabilityRequest.RoomOccupancy(
                                adults = bookingRequest.numAdults,
                                children = bookingRequest.numChildren
                            )
                        )
                    ),
                    getIsAdvancePayment = 1
                )
            )
        )
        .flatMap { availabilityRes ->
            val hotelAriList = availabilityRes.hotelAris
            if (hotelAriList.isNullOrEmpty()) {
                return@flatMap Mono.error(RuntimeException("No hotel availability found for the given dates."))
            }
            val firstHotelAri = hotelAriList.first()
            val roomTypes = firstHotelAri.roomTypes
            if (roomTypes.isNullOrEmpty()) {
                return@flatMap Mono.error(RuntimeException("No room types available for the given dates."))
            }

            // Using the first available room type for demonstration
            val idRoomType = roomTypes.first().idRoomType ?: return@flatMap Mono.error(RuntimeException("Room type ID is missing."))
            val totalPrice = roomTypes.first().totalPriceWithTax // Or basePrice if tax is calculated later

            if (totalPrice == null) {
                logger.warn("Total price not found in room availability response. Using expectedTotalPrice from booking request.")
                bookingRequest.expectedTotalPrice ?: return@flatMap Mono.error(RuntimeException("Cannot determine booking price: missing from availability and request."))
            }
            val finalPrice = totalPrice ?: bookingRequest.expectedTotalPrice!!

            logger.info("Found available room type: $idRoomType with price: $finalPrice")

            // 2. Create Customer
            val uniqueEmail = "kotlin.user." + UUID.randomUUID().toString().substring(0, 8) + "@example.com"
            customerService.createCustomer(
                CustomerCreationRequest(
                    customer = CustomerCreationRequest.Customer(
                        firstname = bookingRequest.firstName,
                        lastname = bookingRequest.lastName,
                        email = uniqueEmail,
                        passwd = "password123", // In a real app, generate/hash securely
                        active = 1,
                        idShop = 1,
                        idGender = 1, // Assuming male for 1, female for 2
                        phone = bookingRequest.phone,
                        newsletter = 0,
                        optin = 0,
                        idDefaultGroup = 3 // Default customer group
                    )
                )
            )
            .flatMap { customerRes ->
                val customerId = customerRes.customer?.id ?: throw RuntimeException("Customer ID is missing from response.")
                val secureKey = customerRes.customer.secureKey ?: throw RuntimeException("Secure Key is missing from response.")
                logger.info("Customer created with ID: $customerId and Secure Key: $secureKey")

                // 3. Create Customer Address
                addressService.createAddress(
                    AddressCreationRequest(
                        address = AddressCreationRequest.Address(
                            idCustomer = customerId,
                            idCountry = bookingRequest.countryId,
                            idState = bookingRequest.stateId,
                            alias = "My Booking Address",
                            lastname = bookingRequest.lastName,
                            firstname = bookingRequest.firstName,
                            address1 = bookingRequest.address1,
                            city = bookingRequest.city,
                            postcode = bookingRequest.postcode,
                            phone = bookingRequest.phone,
                            active = 1
                        )
                    )
                )
                .flatMap { addressRes ->
                    val addressId = addressRes.address?.id ?: throw RuntimeException("Address ID is missing from response.")
                    logger.info("Address created with ID: $addressId")

                    // 4. Create a Cart
                    val cartBookingEntry = CartCreationRequest.Booking(
                        idHotel = bookingRequest.hotelId.toString(),
                        idProduct = idRoomType,
                        dateFrom = dateFromStr,
                        dateTo = dateToStr
                    )

                    cartService.createCart(
                        CartCreationRequest(
                            cart = CartCreationRequest.Cart(
                                idCurrency = "1000", // Example currency ID
                                idCustomer = customerId, // Associate cart with customer
                                idGuest = "1", // Placeholder might be dynamic
                                idLang = "1",  // English
                                idAddressDelivery = addressId,
                                idAddressInvoice = addressId,
                                secureKey = secureKey,
                                isAdvancePayment = "1", // Or "0" based on your flow
                                dateAdd = LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE),
                                dateUpd = LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE),
                                associations = CartCreationRequest.Associations(
                                    cartBookings = listOf(cartBookingEntry)
                                )
                            )
                        )
                    )
                    .flatMap { cartRes ->
                        val cartId = cartRes.cart?.id ?: throw RuntimeException("Cart ID is missing from response.")
                        logger.info("Cart created with ID: $cartId")

                        // 5. Add Room Booking to Cart (explicitly calling this step as per Postman)
                        cartBookingService.addRoomBookingToCart(
                            CartBookingRequest(
                                cartBooking = CartBookingRequest.CartBooking(
                                    idCart = cartId,
                                    idRoomType = idRoomType,
                                    idHotel = bookingRequest.hotelId.toString(),
                                    quantity = 1, // Assuming one room of this type
                                    dateFrom = dateFromStr,
                                    dateTo = dateToStr,
                                    adults = bookingRequest.numAdults,
                                    children = bookingRequest.numChildren
                                )
                            )
                        )
                        .flatMap { cartBookingRes ->
                            val bookingEntryId = cartBookingRes.booking?.id ?: throw RuntimeException("Booking entry ID is missing from response.")
                            logger.info("Room booking added to cart with ID: $bookingEntryId")

                            // 6. Finalize Order
                            // IMPORTANT: total_paid, total_products, total_products_wt need to be dynamically calculated.
                            // The provided Postman example has hardcoded values. You *must* implement
                            // proper price calculation here.
                            val totalPaid = finalPrice
                            val totalProducts = finalPrice / 1.21 // Example: reverse tax calculation if totalPriceWithTax was used
                            val totalProductsWt = finalPrice // Example: assuming same for simplicity

                            orderService.finalizeOrder(
                                OrderFinalizationRequest(
                                    order = OrderFinalizationRequest.Order(
                                        idCart = cartId,
                                        idCustomer = customerId,
                                        idAddressDelivery = addressId,
                                        idAddressInvoice = addressId,
                                        idLang = "1",
                                        idCarrier = 0,
                                        idShopGroup = 1,
                                        idShop = 1,
                                        currentState = 1, // 1: Payment accepted, 2: Payment Pending, etc.
                                        payment = "Bank Wire", // Matches Postman, choose your payment method
                                        module = "ps_wirepayment", // Corresponds to payment module
                                        secureKey = secureKey,
                                        totalPaid = totalPaid,
                                        totalPaidReal = totalPaid,
                                        totalProducts = totalProducts,
                                        totalProductsWt = totalProductsWt,
                                        roundMode = 1,
                                        roundType = 1,
                                        conversionRate = "1.000000",
                                        reference = "BOOK" + UUID.randomUUID().toString()
                                            .substring(0, 8), // Unique reference
                                        idCurrency = 840, // USD
                                        invoiceNumber = 1, // Needs to be unique/managed by QloApps usually
                                        invoiceDate = LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE),
                                        valid = 1,
                                        dateAdd = LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE),
                                        dateUpd = LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE),
                                        transactionId = UUID.randomUUID().toString(), // Unique transaction ID
                                        paymentType = 1, // 1: Cash, 2: Bank Transfer, etc.
                                        associations = OrderFinalizationRequest.Associations(
                                            bookings = listOf(
                                                OrderFinalizationRequest.Booking(id = bookingEntryId)
                                            )
                                        )
                                    )
                                )
                            )
                            .map { orderRes ->
                                logger.info("Order finalized successfully with ID: ${orderRes.order?.id}")
                                BookingResponse(
                                    status = "SUCCESS",
                                    message = "Booking completed successfully!",
                                    orderId = orderRes.order?.id,
                                    customerId = customerId,
                                    cartId = cartId,
                                    roomTypeIdBooked = idRoomType
                                )
                            }
                        }
                    }
                }
            }
        }
        .onErrorResume(RuntimeException::class.java) { e ->
            logger.error( "Booking flow failed: ${e.message}", e)
            Mono.just(
                BookingResponse(
                    status = "FAILED",
                    message = "Booking failed: ${e.message}"
                )
            )
        }
    }
}