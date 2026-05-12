```java
package com.example.project.soap;

import com.example.project.model.AttendanceSoapData;
import jakarta.xml.soap.SOAPBody;
import jakarta.xml.soap.SOAPElement;
import jakarta.xml.soap.SOAPMessage;
import org.junit.jupiter.api.Test;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import jakarta.xml.parsers.DocumentBuilderFactory;
import jakarta.xml.soap.MessageFactory;
import jakarta.xml.soap.SOAPException;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SoapParserTest {

    @Test
    public void testExtractStrDataList() throws SOAPException {
        MessageFactory factory = MessageFactory.newInstance();
        SOAPMessage message = factory.createMessage();
        SOAPBody body = message.getSOAPBody();
        SOAPElement element = body.addChildElement("strDataList");
        element.setValue("test");

        String result = SoapParser.extractStrDataList(body);
        assertEquals("test", result);
    }

    @Test
    public void testExtractStrDataListNull() throws SOAPException {
        MessageFactory factory = MessageFactory.newInstance();
        SOAPMessage message = factory.createMessage();
        SOAPBody body = message.getSOAPBody();

        String result = SoapParser.extractStrDataList(body);
        assertEquals("", result);
    }

    @Test
    public void testParseTextFormat() {
        String raw = "strDataList>1 2022-01-01 08:00 IN\n2 2022-01-01 09:00 OUT";
        List<AttendanceSoapData> result = SoapParser.parseTextFormat(raw);
        assertEquals(2, result.size());
    }

    @Test
    public void testParseXMLString() throws Exception {
        String xml = "<root><row><userid>1</userid><time>2022-01-01 08:00</time><direction>IN</direction></row></root>";
        List<AttendanceSoapData> result = SoapParser.parseXMLString(xml);
        assertEquals(1, result.size());
    }

    @Test
    public void testTraverse() throws SOAPException {
        MessageFactory factory = MessageFactory.newInstance();
        SOAPMessage message = factory.createMessage();
        SOAPBody body = message.getSOAPBody();
        SOAPElement element = body.addChildElement("row");
        SOAPElement child = element.addChildElement("userid");
        child.setValue("1");
        child = element.addChildElement("time");
        child.setValue("2022-01-01 08:00");
        child = element.addChildElement("direction");
        child.setValue("IN");

        List<AttendanceSoapData> result = new ArrayList<>();
        SoapParser.traverse(element, result);
        assertEquals(1, result.size());
    }

    @Test
    public void testParse() throws Exception {
        Document document = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new ByteArrayInputStream("<root><row><userid>1</userid><time>2022-01-01 08:00</time><direction>IN</direction></row></root>".getBytes()));
        Element root = document.getDocumentElement();
        MessageFactory factory = MessageFactory.newInstance();
        SOAPMessage message = factory.createMessage();
        SOAPBody body = message.getSOAPBody();
        body.addChildElement(root);

        List<AttendanceSoapData> result = SoapParser.parse(message);
        assertEquals(1, result.size());
    }
}
```