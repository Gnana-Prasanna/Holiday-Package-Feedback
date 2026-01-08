package com.example.feedback.controller;

import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.feedback.entity.Feedback;
import com.example.feedback.service.FeedbackService;

@RestController
@RequestMapping("/api/feedback")
public class FeedbackController {
	private static final Logger logger=LogManager.getLogger(FeedbackController.class);

    private final FeedbackService service;

    public FeedbackController(FeedbackService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Feedback> submitFeedback(
            @Valid @RequestBody Feedback feedback) {
    	logger.info("Submitting traveller feedback");
    	logger.debug("Feedback data:  {}",feedback);
        return new ResponseEntity<>(service.submitFeedback(feedback), HttpStatus.CREATED);
    }

    @GetMapping
    public List<Feedback> getAllFeedback() {
        return service.getAllFeedback();
    }

    @GetMapping("/{id}")
    public Feedback getFeedbackById(@PathVariable Long id) {
        return service.getFeedbackById(id);
    }
}


