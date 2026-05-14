package com.example.rivarly.dto.informing;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
public class ManualNotificationRequest {
    private String subject;
    private String message;
}
