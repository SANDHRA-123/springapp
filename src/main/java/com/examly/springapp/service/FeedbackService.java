// FeedbackService.java (interface)
package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Feedback;

public interface FeedbackService {
    Feedback createFeedback(Feedback feedback);
    List<Feedback> getAllFeedback();
    Feedback getFeedbackById(Long id);
}
