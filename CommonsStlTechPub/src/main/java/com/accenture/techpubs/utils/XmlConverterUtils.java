package com.accenture.techpubs.utils;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;
import java.io.StringReader;
import java.io.StringWriter;

public class XmlConverterUtils {

    public static <T> T convertXmlToDTO(String xml, Class<T> clazz) throws JAXBException {
        JAXBContext context = JAXBContext.newInstance(clazz);
        Unmarshaller unmarshaller = context.createUnmarshaller();

        StringReader reader = new StringReader(xml);

        return clazz.cast(unmarshaller.unmarshal(reader));
    }

    public static String convertDtoToXml(Object dto) throws JAXBException {
        StringWriter writer = new StringWriter();

        JAXBContext context = JAXBContext.newInstance(dto.getClass());
        Marshaller marshaller = context.createMarshaller();

        marshaller.marshal(dto, writer);

        return writer.toString();
    }
}
