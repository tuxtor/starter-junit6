package com.vorozco.spring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope(scopeName = "singleton")
@Lazy
public class IOMessageRenderer implements MessageRenderer {
    //Generador de mensajes - dependencia
    MessageProvider provider;

    int invocations;

    @Override
    @Autowired
    public void setMessageProvider(@Qualifier("spanishMessageProvider") MessageProvider messageProvider) {
        this.provider = messageProvider;
        System.out.println("IOMessageRenderer ha sido creado " + ++invocations + " veces");
    }

    @Override
    public MessageProvider getMessageProvider() {
        return this.provider;
    }

    @Override
    public void render() {
        IO.println("== Esta es una impresion con Java simplificado ==");
        IO.println(provider.getMessage());

    }

}
