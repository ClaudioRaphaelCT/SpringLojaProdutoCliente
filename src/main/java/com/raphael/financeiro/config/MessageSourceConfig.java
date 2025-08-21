package com.raphael.financeiro.config;

import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ReloadableResourceBundleMessageSource;

@Configuration
public class MessageSourceConfig {

    @Bean
    public MessageSource messageSource() {
        ReloadableResourceBundleMessageSource messageSource = new ReloadableResourceBundleMessageSource();
        messageSource.setDefaultEncoding("UTF-8");
        messageSource.setBasenames(
                "classpath:messages/loja/loja_mensagens_sucesso",
                "classpath:messages/loja/loja_mensagens_erro",
                "classpath:messages/produto/produto_mensagens_sucesso",
                "classpath:messages/produto/produto_mensagens_erro",
                "classpath:messages/cliente/cliente_mensagens_erro",
                "classpath:messages/cliente/cliente_mensagens_sucesso"
        );
        return messageSource;
    }
}
