package com.csoft.web;

import com.csoft.config.Person;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@Slf4j
public class HelloController {
    @Value("${person.name}")
    private String personName;
    @Value("${person.address[0]}")
    private String address1;
    @Value("${msg1}")
    private String msg1;
    @Value("${msg2}")
    private String msg2;


    @Autowired
    private Environment environment;

    @Autowired
    private Person person;

    @GetMapping("/hello")
    public String hello(){
        log.info("日常开发打印日志！！");
        log.error("服务器展示异常日志！！");
        Package pkg = Package.getPackage("org.slf4j");
        System.out.println("Implementation Version: " + pkg.getImplementationVersion());

        String personNameFromEnv = environment.getProperty("person.name");

        System.out.println(person.getAddress());

        return "helle Spring Boot 20251130!!!！!"+personName + address1+msg1+msg2+personNameFromEnv;
    }

}
