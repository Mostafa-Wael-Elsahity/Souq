package com.phoenix.Souq.service;

import com.phoenix.Souq.dto.ReviewDto;
import com.phoenix.Souq.entity.Review;
import com.phoenix.Souq.mapper.ReviewMapper;
import com.phoenix.Souq.repository.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;

    @Autowired
    public ReviewService(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
    }

    public List<ReviewDto> getAllReviews() {
        return ReviewMapper.INSTANCE.toDtoList(reviewRepository.findAll());
    }


    public ReviewDto getReviewById(Long id) {
        return ReviewMapper.INSTANCE.toDto(reviewRepository.findById(id).get());
    }

    public ReviewDto createReview(ReviewDto reviewDto) {
        Review review = ReviewMapper.INSTANCE.toEntity(reviewDto);
        review = reviewRepository.save(review);
        return ReviewMapper.INSTANCE.toDto(review);
    }

    public ReviewDto updateReview(Long id, ReviewDto reviewDto) {
        Review review = ReviewMapper.INSTANCE.toEntity(reviewDto);
        review.setId(id);
        review = reviewRepository.save(review);
        return ReviewMapper.INSTANCE.toDto(review);
    }

    public void deleteReview(Long id) {
        reviewRepository.deleteById(id);
    }


}

