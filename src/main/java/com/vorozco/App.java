package com.vorozco;

import com.vorozco.decoupled.MessageProvider;
import com.vorozco.decoupled.MessageRenderer;
import com.vorozco.decoupled.MessageSupportFactory;

/**
 * Hello world!
 */
public class App {
    static void main(String[] args) {

        //Dependencia
        MessageProvider provider = MessageSupportFactory.getInstance().getMessageProvider().get();

        //Dependiente
        MessageRenderer renderer = MessageSupportFactory.getInstance().getMessageRenderer().get();
        renderer.setMessageProvider(provider);
        renderer.render();
    }
}
