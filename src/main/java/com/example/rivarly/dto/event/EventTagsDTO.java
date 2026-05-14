package com.example.rivarly.dto.event;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class EventTagsDTO {
    private Long id;
    private String title;
    private String description;
}