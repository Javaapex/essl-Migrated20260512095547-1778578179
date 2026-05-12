```java
package com.example.project.soap;

import jakarta.xml.soap.SOAPConnectionFactory;
import jakarta.xml.soap.SOAPConnection;
import jakarta.xml.soap.SOAPMessage;
import jakarta.xml.soap.SOAPPart;
import jakarta.xml.soap.SOAPEnvelope;
import jakarta.xml.soap.SOAPBody;
import jakarta.xml.soap.SOAPElement;
import jakarta.xml.soap.MessageFactory;
import jakarta.xml.soap.Name;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class SoapClientTest {

    @Test
    public void testBuildRequest() throws Exception {
        // Test with valid input
        SOAPMessage message = SoapClient.class.newInstance().buildRequest("2022-01-01", "2022-01-31");
        SOAPPart soapPart = message.getSOAPPart();
        SOAPEnvelope envelope = soapPart.getEnvelope();
        SOAPBody body = envelope.getBody();
        SOAPElement method = (SOAPElement) body.getChildElements().next();

        assertEquals("GetTransactionsLog", method.getName().getLocalName());
        assertEquals("tem", method.getNamespaceURI());

        SOAPElement fromElement = (SOAPElement) method.getChildElements().next();
        assertEquals("FromDateTime", fromElement.getName().getLocalName());
        assertEquals("tem", fromElement.getNamespaceURI());
        assertEquals("2022-01-01 00:00:00", fromElement.getTextContent());

        SOAPElement toElement = (SOAPElement) method.getChildElements().next();
        assertEquals("ToDateTime", toElement.getName().getLocalName());
        assertEquals("tem", toElement.getNamespaceURI());
        assertEquals("2022-01-31 23:59:59", toElement.getTextContent());

        SOAPElement serialNumberElement = (SOAPElement) method.getChildElements().next();
        assertEquals("SerialNumber", serialNumberElement.getName().getLocalName());
        assertEquals("tem", serialNumberElement.getNamespaceURI());
        assertEquals("JJA1251900136", serialNumberElement.getTextContent());

        SOAPElement usernameElement = (SOAPElement) method.getChildElements().next();
        assertEquals("UserName", usernameElement.getName().getLocalName());
        assertEquals("tem", usernameElement.getNamespaceURI());
        assertEquals("dummy", usernameElement.getTextContent());

        SOAPElement passwordElement = (SOAPElement) method.getChildElements().next();
        assertEquals("UserPassword", passwordElement.getName().getLocalName());
        assertEquals("tem", passwordElement.getNamespaceURI());
        assertEquals("Dummy@123", passwordElement.getTextContent());

        SOAPElement dataListElement = (SOAPElement) method.getChildElements().next();
        assertEquals("strDataList", dataListElement.getName().getLocalName());
        assertEquals("tem", dataListElement.getNamespaceURI());
        assertEquals("", dataListElement.getTextContent());

        assertEquals("http://tempuri.org/GetTransactionsLog", message.getMimeHeaders().getHeader("SOAPAction"));
    }

    @Test
    public void testCallSoap() throws Exception {
        // Test with valid input
        SOAPMessage response = SoapClient.class.newInstance().callSoap("2022-01-01", "2022-01-31");
        // Basic assertion to ensure the response is not null
        assertNotNull(response);
    }

    @Test
    public void testCallSoap_InvalidFrom() {
        // Test with invalid input
        assertThrows(Exception.class, () -> SoapClient.class.newInstance().callSoap("invalid", "2022-01-31"));
    }

    @Test
    public void testCallSoap_InvalidTo() {
        // Test with invalid input
        assertThrows(Exception.class, () -> SoapClient.class.newInstance().callSoap("2022-01-01", "invalid"));
    }
}
```