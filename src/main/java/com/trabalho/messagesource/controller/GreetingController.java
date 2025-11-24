package com.trabalho.messagesource.controller;

import org.springframework.context.MessageSource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Locale;

@RestController
@RequestMapping("/api")
public class GreetingController {

    private final MessageSource messageSource;

    // Injeção de dependência do MessageSource
    public GreetingController(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    @GetMapping("/ola")
    public String getGreeting(
            @RequestParam(name = "nome", defaultValue = "User") String nome,
            Locale locale) { // O Spring injeta o Locale automaticamente baseado no Header

        // 1. Buscamos a mensagem simples
        String ola = messageSource.getMessage("saudacao.ola", null, locale);

        // 2. Buscamos a mensagem com parâmetro (o nome)
        // O array de Objects substitui os placeholders {0}, {1}, etc.
        String mensagemCompleta = messageSource.getMessage("saudacao.usuario", new Object[]{nome}, locale);

        return ola + " " + mensagemCompleta;
    }
}
