package com.vorozco.decoupled;

import java.util.Optional;
import java.util.Properties;

public class MessageSupportFactory {

    //#1 Instancia que representa la existencia de factory
    private static final MessageSupportFactory instance;
    private Properties props;


    //#2 Bloque static que genere esta instancia
    static {
        instance = new MessageSupportFactory();
    }

    //#3 Configurar el proveedor (constructor)
    private MessageRenderer renderer;
    private MessageProvider provider;

    private MessageSupportFactory() {
        // Voy a decidir quien es la implementacion concreta
        props = new Properties();

        try {
            props.load(this.getClass().getResourceAsStream("/spring_ioc.properties"));

            var rendererClass = props.getProperty("renderer.class");
            var providerClass = props.getProperty("provider.class");
            provider = (MessageProvider) Class.forName(providerClass)
                    .getDeclaredConstructor().newInstance();
            renderer = (MessageRenderer) Class.forName(rendererClass)
                    .getDeclaredConstructor().newInstance();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //#4 Acceder a la instancia SIN generar un new MessageSupportFactory
    public static MessageSupportFactory getInstance() {
        return instance;
    }

    //#5 Metodos para acceder a los objetos fabricados
    public Optional<MessageRenderer> getMessageRenderer() {
        return Optional.ofNullable(renderer);
    }

    public Optional<MessageProvider> getMessageProvider() {
        return Optional.ofNullable(provider);
    }

}
