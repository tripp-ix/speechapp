package com.trippix.speechapp;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDate;
import java.util.List;
import java.util.concurrent.*;
import java.util.stream.IntStream;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import com.trippix.speechapp.data.SpeechRepository;
import com.trippix.speechapp.model.Speech;


@SpringBootTest
@ActiveProfiles("test")
public class PerformanceTest {

    @Autowired
    SpeechRepository speechRepo;

    @Autowired
    MockMvc mockMvc;

    // set database of 10000 dummy entries
    @BeforeEach
    void setDatabase() {
        for (int i = 0; i < 10000; i++) {
            Speech s = new Speech();
            s.setTitle("Speech" + i);
            s.setSpeaker("Speaker");
            s.setType(Speech.Type.CIVIL_RIGHTS);
            s.setDate(LocalDate.now());
            s.setAudioFileName("speech.mp3");
            speechRepo.save(s);
        }
    }

    // pagination performance
    @Test
    void testPaginationPerformance() {
        long start = System.currentTimeMillis();

        Page<Speech> page = speechRepo.findAll(PageRequest.of(0, 20));

        long duration = System.currentTimeMillis() - start;

        assertEquals(20, page.getContent().size());
        assertTrue(duration < 1000);
    }

    // test for 100 concurrent users
    @Test
    void testConcurrentRequests() throws Exception {

        ExecutorService executor = Executors.newFixedThreadPool(20);

        List<Callable<Void>> tasks = IntStream.range(0, 100)
                .mapToObj(i -> (Callable<Void>) () -> {
                    mockMvc.perform(get("/"))
                            .andExpect(status().isOk());
                    return null;
                }).toList();

        executor.invokeAll(tasks);
        executor.shutdown();

        assertTrue(executor.awaitTermination(10, TimeUnit.SECONDS));
    }


    // Render Time
    @Test
    void testHomePageRenderTime() throws Exception {

        long start = System.currentTimeMillis();

        mockMvc.perform(get("/"))
               .andExpect(status().isOk());

        long duration = System.currentTimeMillis() - start;

        assertTrue(duration < 2000);
    }

}
