package com.vzla.travel.pms.qloapps.mcp.util

import com.fasterxml.jackson.databind.SerializationFeature
import com.fasterxml.jackson.dataformat.xml.XmlMapper
import com.vzla.travel.pms.qloapps.mcp.service.impl.QloAppsBookingFlowServiceImpl
import jakarta.xml.bind.JAXBContext
import jakarta.xml.bind.Marshaller
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Component
import java.io.StringWriter

private val logger: Logger = LoggerFactory.getLogger(QloAppsBookingFlowServiceImpl::class.java) // <--- CHANGED THIS LINE

@Component
class XmlUtil {

    private val xmlMapper: XmlMapper = XmlMapper().apply {
        enable(SerializationFeature.INDENT_OUTPUT) // For pretty-printing
    }

    fun <T : Any> convertToXml(obj: T): String {
        return try {
            val jaxbContext = JAXBContext.newInstance(obj.javaClass)
            val jaxbMarshaller = jaxbContext.createMarshaller()
            jaxbMarshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true)
            val sw = StringWriter()
            jaxbMarshaller.marshal(obj, sw)
            sw.toString()
        } catch (e: Exception) {
            logger.error("Error converting object to XML: {}", e.message, e)
            throw RuntimeException("Failed to convert object to XML", e)
        }
    }
}