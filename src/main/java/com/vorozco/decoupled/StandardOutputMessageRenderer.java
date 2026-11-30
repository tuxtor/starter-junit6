package com.vorozco.decoupled;


public class StandardOutputMessageRenderer implements MessageRenderer {

    //Generador de mensajes - dependencia
    MessageProvider provider;

    @Override
    public void setMessageProvider(MessageProvider messageProvider) {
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
