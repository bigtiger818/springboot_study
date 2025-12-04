package com.csoft.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Data
@ConfigurationProperties(prefix = "person")
public class Person {
    private String name;
    //private String[] address;
    private List<String> address;
}
