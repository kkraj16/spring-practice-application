package org.example.webapp.controller;

import org.example.webapp.dto.DemoDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    @GetMapping("/")
    public ResponseEntity<DemoDTO> demo() {
        DemoDTO response = DemoDTO.builder()
                .status("200")
                .message("Successful forwarding")
                .ip("127.0.0.2")
                .build();
        return ResponseEntity.ok(response);
    }
}
