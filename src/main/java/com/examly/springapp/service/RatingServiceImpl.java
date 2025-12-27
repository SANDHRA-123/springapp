package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Rating;
import com.examly.springapp.repository.RatingRepo;

@Service
public class RatingServiceImpl implements RatingService {

    private final RatingRepo repo;

    public RatingServiceImpl(RatingRepo repo) {
        this.repo = repo;
    }

    @Override
    public Rating createRating(Rating rating) {
        return repo.save(rating);
    }

    @Override
    public List<Rating> getAllRatings() {
        return repo.findAll();
    }

    @Override
    public Rating getRatingById(Long id) {
        return repo.findById(id).orElse(null);
    }
}
