package com.hospital.registration_service;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/registration")
public class RegistrationController {

    private final RestTemplate restTemplate;

    public RegistrationController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @PostMapping
    public RegistrationResponse register(@RequestBody RegistrationRequest request) {

        RegistrationResponse response = new RegistrationResponse();
        response.setIdPendaftaran("REG-101");
        response.setStatus("MENUNGGU");
        response.setNomorAntrian(23);
        response.setPesan("Pendaftaran berhasil. Mohon menunggu panggilan.");

        Map<String, String> body = new HashMap<>();
        body.put("idPendaftaran", response.getIdPendaftaran());

        String url = "http://localhost:8081/queue/generate";

        Object queueResult = restTemplate.postForObject(url, body, Object.class);

        System.out.println("QUEUE RESPONSE: " + queueResult);

        return response;
    }
}
