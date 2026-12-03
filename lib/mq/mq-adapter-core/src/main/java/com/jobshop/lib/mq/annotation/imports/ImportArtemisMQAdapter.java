package com.jobshop.lib.mq.annotation.imports;

import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Import;
import org.springframework.jms.annotation.EnableJms;
import com.jobshop.lib.mq.annotation.config.ImportMQInterceptor;
import com.jobshop.lib.mq.core.service.MQClientServiceImpl;
import com.jobshop.lib.mq.core.service.MQListenerServiceImpl;
import com.jobshop.lib.mq.core.service.MQRequestContextServiceImpl;


import java.lang.annotation.*;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Import(ImportArtemisMQAdapter.Root.class)
public @interface ImportArtemisMQAdapter {

    //    @Configuration
    @EnableJms
//    @PropertySource("${com.jobshop.lib.common-config-location}/message-queue-config.properties")
    @AllArgsConstructor
    @Import({MQClientServiceImpl.class, ImportMQInterceptor.class , MQRequestContextServiceImpl.class, MQListenerServiceImpl.class
    })
    class Root {
        //        @Bean
//        public MessageConverter jmsJSONMessageConverter() {
//            MappingJackson2MessageConverter converter = new MappingJackson2MessageConverter();
//            converter.setTargetType(MessageType.TEXT);
//            converter.setTypeIdPropertyName("_type");
//            return converter;
//        }
//
//



    }
}
