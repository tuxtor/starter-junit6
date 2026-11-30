package com.vorozco.spring;

import com.vorozco.metadatos.Victor;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
public class SpanishMessageProvider implements MessageProvider {

    @Override
    @Victor
    public String getMessage() {
        return "Hola mundo desde el proveedor";
    }
}
