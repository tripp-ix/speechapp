package com.trippix.speechapp.model;

import java.time.LocalDate;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;

@Entity
public class Speech {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String speaker;

    @Enumerated(EnumType.STRING)
    private Type type;

    private LocalDate date;
    private String audioFileName;
    
    private boolean hasAudio;

    @Column(length = 1000000)
    private String content;

    public Speech() {
    }

    public Speech(String title, String speaker, Type type, LocalDate date, String audioFileName, boolean hasAudio,
            String content) {
        this.title = title;
        this.speaker = speaker;
        this.type = type;
        this.date = date;
        this.audioFileName = audioFileName;
        this.hasAudio = hasAudio;
        this.content = content;
    }

    public enum Type {
        WAR,
        CIVIL_RIGHTS,
        POLITICS
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id){
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSpeaker() {
        return speaker;
    }

    public void setSpeaker(String speaker) {
        this.speaker = speaker;
    }

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getAudioFileName() {
        return audioFileName;
    }

    public void setAudioFileName(String audioFileName) {
        this.audioFileName = audioFileName;
    }

    public boolean getHasAudio() {
        return hasAudio;
    }

    public void setHasAudio(boolean hasAudio) {
        this.hasAudio = hasAudio;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    @Override
    public String toString() {
        return "Speech [title=" + title + ", speaker=" + speaker + ", type=" + type + ", date=" + date + "]";
    }
}
