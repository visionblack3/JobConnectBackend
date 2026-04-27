package com.jobApp.demo.Service;

import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class SmsService {

    @Value("${twilio.account_sid}")
    private String accountSid;

    @Value("${twilio.auth_token}")
    private String authToken;

    @Value("${twilio.phone_number}")
    private String fromNumber;

    @PostConstruct
    public void initTwilio() {
        if (accountSid != null && !accountSid.isEmpty() && authToken != null && !authToken.isEmpty()) {
            Twilio.init(accountSid, authToken);
            System.out.println("Twilio initialized successfully for JobConnect Railway Deployment.");
        }
    }


    @Async
    public void send(String toPhoneNumber, String messageBody) {
        try {
            if (toPhoneNumber == null || toPhoneNumber.trim().isEmpty()) {
                return;
            }

            Message.creator(
                    new PhoneNumber(toPhoneNumber),
                    new PhoneNumber(fromNumber), // CHANGED: Now using the injected @Value
                    messageBody
            ).create();

            System.out.println("SUCCESS: SMS sent to " + toPhoneNumber);

        } catch (Exception e) {
            System.err.println("TWILIO ERROR for " + toPhoneNumber + ": " + e.getMessage());
        }
    }
}