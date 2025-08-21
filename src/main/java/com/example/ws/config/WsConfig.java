package com.example.ws.config;

import com.example.ws.adapters.WsAdapter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;

@Configuration
public class WsConfig {

    @Bean
    public WsAdapter wsAdapter() {
        Jaxb2Marshaller marshaller = new Jaxb2Marshaller();
        marshaller.setContextPath("com.example.ws.core.model");
        WsAdapter wsAdapter = new WsAdapter();
        wsAdapter.setDefaultUri("http://example.com");
        wsAdapter.setMarshaller(marshaller);
        wsAdapter.setUnmarshaller(marshaller);
        return wsAdapter;
    }
}
