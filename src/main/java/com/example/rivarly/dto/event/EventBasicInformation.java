package com.example.rivarly.dto.event;

import com.example.rivarly.model.event.EventState;
import com.example.rivarly.model.event.EventTags;
import com.example.rivarly.model.user.Profile;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EventBasicInformation {
    private UUID id;
    private String title;
    private String description;
    private String iconName;
    private Profile organizer;
    private Set<EventTags> tags;
    private List<EventState> states;
}
