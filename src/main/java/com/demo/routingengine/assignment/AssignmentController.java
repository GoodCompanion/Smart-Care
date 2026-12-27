package com.demo.routingengine.assignment;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AssignmentController {

    private final AssignmentService service;

    @Autowired
    public AssignmentController(AssignmentService service) {
        this.service = service;
    }

    @PostMapping("/assign")
    public ResponseEntity<AssignResponse> assign(@RequestBody @Valid AssignRequest request) {
        return ResponseEntity.ok(service.assign(request));
    }

    @PatchMapping("/availability/reset")
    public ResponseEntity<Integer> resetAvailability() {
        return ResponseEntity.ok(service.markAllAsAvailable());
    }
}
