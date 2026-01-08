package com.example.feedback.service;

import java.util.List;
import com.example.feedback.entity.Feedback;

public interface FeedbackService {

    Feedback submitFeedback(Feedback feedback);
    List<Feedback> getAllFeedback();
    Feedback getFeedbackById(Long id);
}
