package com.vorozco.spring;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Country {

    @Value("#{${country}.toUpperCase()}")
    private String name;

    @Value("#{timezone.name}")
    private String timezone;

    public String getName(){
        return  this.name;
    }

    public String getTimezone(){
        return this.timezone;
    }
}
