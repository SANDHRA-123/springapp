// FeedbackServiceImpl.java (implementation)
package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Feedback;
import com.examly.springapp.repository.FeedbackRepo;

@Service
public class FeedbackServiceImpl implements FeedbackService {

    private final FeedbackRepo repo;

    @Autowired
    public FeedbackServiceImpl(FeedbackRepo repo) {
        this.repo = repo;
    }

    @Override
    public Feedback createFeedback(Feedback feedback) {
        return repo.save(feedback);
    }

    @Override
    public List<Feedback> getAllFeedback() {
        return repo.findAll();
    }

    @Override
    public Feedback getFeedbackById(Long id) {
        return repo.findById(id).orElse(null);
    }
}
