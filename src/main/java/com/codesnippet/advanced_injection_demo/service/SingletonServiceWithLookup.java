package com.codesnippet.advanced_injection_demo.service;

import org.springframework.beans.factory.annotation.Lookup;
import org.springframework.stereotype.Service;

@Service
public class SingletonServiceWithLookup {

    public void serve() {
        PrototypeBean bean = getPrototype();
        bean.print();
    }

    @Lookup
    public PrototypeBean getPrototype() {
        return null; // Spring overrides this method internally
    }

}
