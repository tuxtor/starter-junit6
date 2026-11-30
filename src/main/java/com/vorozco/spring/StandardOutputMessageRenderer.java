package com.vorozco.spring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class StandardOutputMessageRenderer implements MessageRenderer {

    MessageProvider provider;

    public StandardOutputMessageRenderer(@Qualifier("brazilianMessageProvider") MessageProvider provider){
        this.provider = provider;
    }

    @Override
    public void setMessageProvider(MessageProvider messageProvider) {
        IO.println("Se ejecuta la opcion por setter");
        this.provider = messageProvider;
    }

    @Override
    public MessageProvider getMessageProvider() {
        return this.provider;
    }

    @Override
    public void render() {
        System.out.println("== Esta es una impresion clasica ==");
        System.out.println(provider.getMessage());
    }

}
