package com.example.feedback.service;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

import com.example.feedback.entity.Feedback;
import com.example.feedback.exception.FeedbackNotFoundException;
import com.example.feedback.repository.FeedbackRepository;

@Service
public class FeedbackServiceImpl implements FeedbackService {

    private static final Logger logger =
            LogManager.getLogger(FeedbackServiceImpl.class);

    private final FeedbackRepository repository;

    public FeedbackServiceImpl(FeedbackRepository repository) {
        this.repository = repository;
    }

    @Override
    public Feedback submitFeedback(Feedback feedback) {
        logger.info("Submitting feedback for package {}", feedback.getPackageId());
        return repository.save(feedback);
    }

    @Override
    public List<Feedback> getAllFeedback() {
        return repository.findAll();
    }

    @Override
    public Feedback getFeedbackById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new FeedbackNotFoundException("Feedback not found with id: " + id));
    }
}
