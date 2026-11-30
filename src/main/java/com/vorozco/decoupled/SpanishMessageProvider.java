package com.vorozco.decoupled;


import com.vorozco.metadatos.Victor;

public class SpanishMessageProvider implements MessageProvider {

    @Override
    @Victor
    public String getMessage() {
        return "Hola mundo desde el proveedor";
    }
}
