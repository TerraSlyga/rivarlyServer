package com.example.rivarly.mapper;

import com.example.rivarly.dto.event.EventTagsDTO;
import com.example.rivarly.model.event.EventTags;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EventTagMapper {

    EventTagsDTO toDto(EventTags eventTag);
}
