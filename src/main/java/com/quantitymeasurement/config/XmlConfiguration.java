/*
 * Class Name  : XmlConfiguration
 * Description : Configures XML HTTP message conversion for Spring MVC.
 * Author      : Utakarsh Jain
 * Date        : 19/11/2026
 */
package com.quantitymeasurement.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.converter.xml.JacksonXmlHttpMessageConverter;

@Configuration
public class XmlConfiguration {

    // Registers a Jackson XML converter bean for XML request/response handling.
    @Bean
    public JacksonXmlHttpMessageConverter jacksonXmlHttpMessageConverter() {
        return new JacksonXmlHttpMessageConverter();
    }
}