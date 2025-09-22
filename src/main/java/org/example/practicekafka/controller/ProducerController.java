package org.example.practicekafka.controller;

import lombok.RequiredArgsConstructor;
import org.example.practicekafka.service.ProducerService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/send")
public class ProducerController {

    private final ProducerService producerService;

    @GetMapping("/{message}")
    public String send(@PathVariable String message) {
        producerService.send(message);
        return "success";
    }

}
