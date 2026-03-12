package com.trippix.speechapp.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;

import com.trippix.speechapp.data.SpeechRepository;
import com.trippix.speechapp.model.Speech;

@Controller
@RequestMapping("/admin")
public class AdminSpeechController {

    private final SpeechRepository speechRepo;

    public AdminSpeechController(SpeechRepository speechRepo) {
        this.speechRepo = speechRepo;
    }

    // add form
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("speech", new Speech());
        return "adminForm";
    }

    // save the add or edit
    @PostMapping("/save")
    public String saveSpeech(@ModelAttribute Speech speech) {

        // If admin leaves audio field blank, remove audio
        if (speech.getAudioFileName() != null && speech.getAudioFileName().isBlank()) {
            speech.setAudioFileName(null);
        }

        speechRepo.save(speech);

        return "redirect:/";
    }

    // edit
    @GetMapping("/edit/{id}")
    public String editSpeech(@PathVariable Long id, Model model) {

        Speech speech = speechRepo.findById(id).orElse(null);
        if (speech == null) {
            return "redirect:/";
        }

        model.addAttribute("speech", speech);
        return "adminForm";
    }

    // delete
    @GetMapping("/delete/{id}")
    public String deleteSpeech(@PathVariable Long id) {
        speechRepo.deleteById(id);
        return "redirect:/";
    }
}
