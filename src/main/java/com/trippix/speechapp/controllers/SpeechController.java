package com.trippix.speechapp.controllers;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;

import com.trippix.speechapp.data.SpeechRepository;
import com.trippix.speechapp.model.Speech;

@Controller
public class SpeechController {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(SpeechController.class);

    private final SpeechRepository speechRepo;

    @Autowired
    public SpeechController(SpeechRepository speechRepo) {
        this.speechRepo = speechRepo;
    }

    // Use repo to sort through database
    @ModelAttribute("speeches")
    public List<Speech> addSpeechesToModel() {
        List<Speech> speeches = new ArrayList<>();
        speechRepo.findAll().forEach(i -> speeches.add(i));

        speeches.sort(Comparator.comparing(Speech::getTitle));

        return speeches;
    }

    // table of contents page + sort + search bar
    @GetMapping("/")
    public String showSpeeches(@RequestParam(required = false) String keyword,
            @RequestParam(required = false) String sort,
            @RequestParam(required = false) String direction,
            Model model) {

        List<Speech> speeches = new ArrayList<>();

        // search functionality
        if (keyword != null && !keyword.isEmpty()) {

            // search for type
            try {
                String normalized = keyword.trim().replace(" ", "_").toUpperCase();
                Speech.Type type = Speech.Type.valueOf(normalized);
                speeches.addAll(speechRepo.findByType(type));
            } catch (IllegalArgumentException e) {
            }

            // search for date
            try {
                LocalDate date = LocalDate.parse(keyword);
                speeches.addAll(speechRepo.findByDate(date));
            } catch (Exception ignored) {
            }

            // search for name
            speeches.addAll(speechRepo.findBySpeaker(keyword));

            // search for speaker
            speeches.addAll(speechRepo.findByTitle(keyword));

            // add everything if keyword is null
        } else {
            speechRepo.findAll().forEach(i -> speeches.add(i));
        }

        // sort functionality
        if (sort != null) {
            switch (sort) {
                case "title":
                    speeches.sort(Comparator.comparing(Speech::getTitle));
                    break;

                case "speaker":
                    speeches.sort(Comparator.comparing(Speech::getSpeaker));
                    break;

                case "type":
                    speeches.sort(Comparator.comparing(s -> s.getType().name()));
                    break;

                case "date":
                    if ("desc".equalsIgnoreCase(direction)) {
                        speeches.sort(Comparator.comparing(Speech::getDate).reversed());
                    } else {
                        speeches.sort(Comparator.comparing(Speech::getDate));
                    }

                    break;

                default:
                    speeches.sort(Comparator.comparing(Speech::getTitle));
            }
        } else {
            speeches.sort(Comparator.comparing(Speech::getTitle));
        }

        model.addAttribute("speeches", speeches);

        return "speeches";
    }

    // Show the speech page by the speeches id
    @GetMapping("/speeches/{id}")
    public String showSpeech(@PathVariable Long id, Model model) {

        Speech speech = speechRepo.findById(id).orElse(null);

        if (speech == null) {
            return "redirect:/speeches";
        }

        model.addAttribute("speech", speech);
        log.info("Viewing speech: {}", speech.getTitle());

        return "speechDetail";
    }
}
