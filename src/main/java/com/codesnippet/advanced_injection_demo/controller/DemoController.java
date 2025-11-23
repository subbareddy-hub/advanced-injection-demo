package com.codesnippet.advanced_injection_demo.controller;

import com.codesnippet.advanced_injection_demo.service.SingletonService;
import com.codesnippet.advanced_injection_demo.service.SingletonServiceWithLookup;
import com.codesnippet.advanced_injection_demo.service.SingletonServiceWithObjectFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {
    @Autowired
    private SingletonServiceWithLookup singletonService;


    @GetMapping("/lookup-test")
    public String test() {
        singletonService.serve();
        singletonService.serve();
        singletonService.serve();
        return "Check console output!";
    }
}
