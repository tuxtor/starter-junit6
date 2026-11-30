package com.vorozco.spring;

import org.springframework.stereotype.Component;

@Component(value = "brazilianMessageProvider")
public class PortugueseMessageProvider implements MessageProvider {

    @Override
    public String getMessage() {
        return "Ola desde a implementação em portugues";
    }
}
