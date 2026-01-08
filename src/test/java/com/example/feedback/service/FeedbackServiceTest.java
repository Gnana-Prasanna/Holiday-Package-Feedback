package com.example.feedback.service;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.feedback.entity.Feedback;
import com.example.feedback.repository.FeedbackRepository;
import com.example.feedback.service.FeedbackServiceImpl;

@ExtendWith(MockitoExtension.class)
class FeedbackServiceTest {

    @Mock
    private FeedbackRepository repository;

    @InjectMocks
    private FeedbackServiceImpl service;

    @Test
    void testSubmitFeedback() {
        Feedback feedback = new Feedback();
        feedback.setRating(5);

        when(repository.save(any())).thenReturn(feedback);

        Feedback saved = service.submitFeedback(feedback);
        assertEquals(5, saved.getRating());
    }

    @Test
    void testGetFeedbackById() {
        Feedback feedback = new Feedback();
        feedback.setId(1L);

        when(repository.findById(1L)).thenReturn(Optional.of(feedback));

        assertNotNull(service.getFeedbackById(1L));
    }
}