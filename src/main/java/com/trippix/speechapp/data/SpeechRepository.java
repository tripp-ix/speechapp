package com.trippix.speechapp.data;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

import com.trippix.speechapp.model.Speech;

@Repository
public interface SpeechRepository extends JpaRepository<Speech, Long> {
    // search by the title
    List<Speech> findByTitle(String keyword);

    // search by speaker name
    List<Speech> findBySpeaker(String keyword);

    // search by the type of speach
    List<Speech> findByType(Speech.Type type);

    // search by the date
    List<Speech> findByDate(LocalDate date);
}
