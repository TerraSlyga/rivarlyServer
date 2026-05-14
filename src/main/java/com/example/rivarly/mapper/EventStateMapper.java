package com.example.rivarly.mapper;

import com.example.rivarly.dto.event.EventStateDTO;

import com.example.rivarly.model.event.EventState;

import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EventStateMapper {

    EventStateDTO toDto(EventState eventState);
}
