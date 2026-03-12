package com.trippix.speechapp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import com.trippix.speechapp.data.SpeechRepository;
import com.trippix.speechapp.model.Speech;

@SpringBootTest
@ActiveProfiles("test")
class SpeechappApplicationTests {

	@Autowired
	SpeechRepository repo;

	@Test
	void testInsertSpeech() {
		Speech speech = new Speech();
		speech.setTitle("Test");
		speech.setSpeaker("Tester");
		speech.setDate(LocalDate.now());
		speech.setType(Speech.Type.CIVIL_RIGHTS);
		speech.setContent("Test content");

		repo.save(speech);

		assertEquals(1, repo.count());
	}

}
