package com.codesnippet.advanced_injection_demo.service;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SingletonServiceWithObjectFactory {
    @Autowired
    private ObjectProvider<PrototypeBean> provider;

    public void serve() {
        provider.getObject().print();
    }
}
