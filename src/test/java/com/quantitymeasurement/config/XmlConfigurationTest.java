/*
 * Class Name  : XmlConfigurationTest
 * Description : Tests XML HTTP message converter bean configuration.
 * Author      : Utakarsh Jain
 * Date        : 02/12/2026
 */
package com.quantitymeasurement.config;

import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.http.converter.xml.JacksonXmlHttpMessageConverter;

import static org.junit.jupiter.api.Assertions.*;

class XmlConfigurationTest {

    // Verifies XmlConfiguration produces a converter supporting application/xml.
    @Test
    void testJacksonXmlHttpMessageConverterBeanCreation() {
        XmlConfiguration configuration = new XmlConfiguration();
        JacksonXmlHttpMessageConverter converter = configuration.jacksonXmlHttpMessageConverter();

        assertNotNull(converter);
        assertTrue(converter.canRead(Object.class, MediaType.APPLICATION_XML));
        assertTrue(converter.canWrite(Object.class, MediaType.APPLICATION_XML));
    }
}
