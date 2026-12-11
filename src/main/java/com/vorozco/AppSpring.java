package com.vorozco;

import com.vorozco.spring.Country;
import com.vorozco.spring.MessageRenderer;
import com.vorozco.spring.MessageDemoConfiguration;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.Arrays;

public class AppSpring {

    private static final Log log = LogFactory.getLog(AppSpring.class);

    static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(
                MessageDemoConfiguration.class);


        MessageRenderer renderer = context.getBean("standardOutputMessageRenderer", MessageRenderer.class);
        renderer.render();

        Country country = context.getBean(Country.class);

        log.info("Country name " + country.getName());
        log.info("Timezone " + country.getTimezone());
    }
}
