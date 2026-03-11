package com.trippix.speechapp;

import java.time.LocalDate;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.trippix.speechapp.data.SpeechRepository;
import com.trippix.speechapp.model.Speech;

@SpringBootApplication
public class SpeechappApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpeechappApplication.class, args);
	}

	

}
