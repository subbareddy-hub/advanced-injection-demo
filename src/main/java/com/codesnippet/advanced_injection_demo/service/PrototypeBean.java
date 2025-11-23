package com.codesnippet.advanced_injection_demo.service;

import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;

@Component
@Scope(value = "prototype")
public class PrototypeBean {
    public void print() {
        System.out.println("New Prototype Instance → " + this);
    }
}
