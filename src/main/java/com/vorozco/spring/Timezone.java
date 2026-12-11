package com.vorozco.spring;

import org.springframework.stereotype.Component;

@Component
public record Timezone (String name){

    public Timezone() {
        this("GMT-3");
    }
}

