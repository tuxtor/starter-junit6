package com.vorozco.decoupled;


public class PortugueseMessageProvider implements MessageProvider {

    @Override
    public String getMessage() {
        return "Ola desde a implementação em portugues";
    }
}
