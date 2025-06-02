package com.vzla.travel.pms.qloapps.mcp.model.api.request

import com.vzla.travel.pms.qloapps.mcp.NoArgAnnotation
import jakarta.xml.bind.annotation.XmlAccessType
import jakarta.xml.bind.annotation.XmlAccessorType
import jakarta.xml.bind.annotation.XmlElement
import jakarta.xml.bind.annotation.XmlRootElement
import jakarta.xml.bind.annotation.XmlType

@NoArgAnnotation
@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "qloapps", namespace = "http://www.w3.org/1999/xlink")
data class RoomAvailabilityRequest(
    @field:XmlElement(name = "hotel_ari")
    val hotelAri: HotelAri
) {

    @NoArgAnnotation
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType
    data class HotelAri(
        @field:XmlElement(name = "id_hotel")
        val idHotel: Int,
        
        @field:XmlElement(name = "date_from")
        val dateFrom: String,
        
        @field:XmlElement(name = "date_to")
        val dateTo: String,
        
        @field:XmlElement(name = "get_available_rooms")
        val getAvailableRooms: Int,
        
        @field:XmlElement(name = "get_booked_rooms")
        val getBookedRooms: Int,
        
        @field:XmlElement(name = "get_partial_available_rooms")
        val getPartialAvailableRooms: Int,
        
        @field:XmlElement(name = "get_unavailable_rooms")
        val getUnavailableRooms: Int,
        
        @field:XmlElement(name = "date_wise_breakdown")
        val dateWiseBreakdown: Int,
        
        @field:XmlElement(name = "associations")
        val associations: Associations,
        
        @field:XmlElement(name = "get_is_advance_payment")
        val getIsAdvancePayment: Int
    )

    @NoArgAnnotation
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType
    data class Associations(
        @field:XmlElement(name = "room_occupancies")
        val roomOccupancies: RoomOccupancies
    )

    @NoArgAnnotation
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType
    data class RoomOccupancies(
        @field:XmlElement(name = "room_occupancy")
        val roomOccupancy: RoomOccupancy
    )

    @NoArgAnnotation
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType
    data class RoomOccupancy(
        @field:XmlElement(name = "adults")
        val adults: Int,
        
        @field:XmlElement(name = "children")
        val children: Int
    )
}