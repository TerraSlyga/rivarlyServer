package com.example.rivarly.mapper;

import com.example.rivarly.dto.event.EventBasicInformation;
import com.example.rivarly.model.event.Event;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface EventMapper {

    EventBasicInformation toEventBasicInformation(Event event);

    Event toEvent(EventBasicInformation eventBasicInformation);

}
