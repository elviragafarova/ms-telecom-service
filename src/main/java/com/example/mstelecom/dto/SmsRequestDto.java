package com.example.mstelecom.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
public class SmsRequestDto {
    private String text;
    private String phoneNumber;

}
