package com.example.mstelecom.controller;

import com.example.mstelecom.dto.SmsRequestDto;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.HttpStatus.ACCEPTED;

@RestController
@RequestMapping("/sms")
public class SmsController {

    @PostMapping
    @ResponseStatus(ACCEPTED)
    public void sendSms(@RequestBody SmsRequestDto smsRequestDto) {
        System.out.println("SMS DTO = " + smsRequestDto);
        System.out.println(smsRequestDto.getPhoneNumber() +" "+ "nomresine" +" "+ smsRequestDto.getText() +" "+ "metni gonderildi");
    }
}
