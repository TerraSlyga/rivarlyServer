package com.example.rivarly.repository.event;

import com.example.rivarly.model.event.EventTags;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EventTagsRepository extends JpaRepository<EventTags, Long> {
    Optional<EventTags> findByTitle(String title);
}