package com.trabalho.messagesource;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Locale;

@SpringBootApplication
public class MessagesourceApplication {

	public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        SpringApplication.run(MessagesourceApplication.class, args);
	}

}
