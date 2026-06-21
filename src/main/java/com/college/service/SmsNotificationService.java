package com.college.service;

import com.college.model.ContactMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

@Service
public class SmsNotificationService {
    private static final Logger log = LoggerFactory.getLogger(SmsNotificationService.class);

    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${sms.enabled:false}")
    private boolean enabled;

    @Value("${sms.admin-phone:9336682380}")
    private String adminPhone;

    @Value("${sms.twilio.account-sid:}")
    private String twilioAccountSid;

    @Value("${sms.twilio.auth-token:}")
    private String twilioAuthToken;

    @Value("${sms.twilio.from-number:}")
    private String twilioFromNumber;

    public void sendComplaintAlert(ContactMessage message) {
        String body = buildMessage(message);
        if (!enabled) {
            log.info("SMS disabled. Admin alert for {}: {}", adminPhone, body);
            return;
        }

        if (isBlank(twilioAccountSid) || isBlank(twilioAuthToken) || isBlank(twilioFromNumber)) {
            log.warn("SMS enabled but Twilio properties are incomplete. Alert not sent.");
            return;
        }

        try {
            String url = "https://api.twilio.com/2010-04-01/Accounts/" + twilioAccountSid + "/Messages.json";
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
            String token = twilioAccountSid + ":" + twilioAuthToken;
            headers.set("Authorization", "Basic " + Base64.getEncoder().encodeToString(token.getBytes(StandardCharsets.UTF_8)));

            MultiValueMap<String, String> form = new LinkedMultiValueMap<>();
            form.add("To", normalizePhone(adminPhone));
            form.add("From", twilioFromNumber);
            form.add("Body", body);

            restTemplate.postForEntity(url, new HttpEntity<>(form, headers), String.class);
            log.info("SMS alert sent to admin phone {}", adminPhone);
        } catch (Exception ex) {
            log.warn("Failed to send SMS alert: {}", ex.getMessage());
        }
    }

    private String buildMessage(ContactMessage message) {
        String name = safe(message.getName());
        String email = safe(message.getEmail());
        String text = safe(message.getMessage());
        if (text.length() > 90) {
            text = text.substring(0, 90) + "...";
        }
        return "LFCS complaint/message from " + name + " (" + email + "): " + text;
    }

    private String normalizePhone(String phone) {
        String cleaned = phone == null ? "" : phone.replace(" ", "");
        if (cleaned.startsWith("+")) {
            return cleaned;
        }
        if (cleaned.length() == 10) {
            return "+91" + cleaned;
        }
        return cleaned;
    }

    private String safe(String value) {
        return value == null || value.isBlank() ? "Not provided" : value.trim();
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
