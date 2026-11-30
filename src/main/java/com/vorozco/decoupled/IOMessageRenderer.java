package com.vorozco.decoupled;


public class IOMessageRenderer implements MessageRenderer {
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
        IO.println("== Esta es una impresion con Java simplificado ==");
        IO.println(provider.getMessage());

    }

}
