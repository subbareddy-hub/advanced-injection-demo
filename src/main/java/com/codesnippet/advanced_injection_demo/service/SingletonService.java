package com.codesnippet.advanced_injection_demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class SingletonService {
    @Autowired
    private PrototypeBean prototypeBean;

    public void serve() {
        prototypeBean.print();
    }
}
