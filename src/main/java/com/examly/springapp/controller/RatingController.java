package com.examly.springapp.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Rating;
import com.examly.springapp.service.RatingService;

@RestController
@RequestMapping("api/ratings")
public class RatingController {

    private final RatingService service;

    public RatingController(RatingService service) {
        this.service = service;
    }

    @PostMapping
    public Rating createRating(@RequestBody Rating rating) {
        return service.createRating(rating);
    }

    @GetMapping
    public List<Rating> getAllRatings() {
        return service.getAllRatings();
    }

    @GetMapping("/{id}")
    public Rating getRatingById(@PathVariable Long id) {
        return service.getRatingById(id);
    }
}
