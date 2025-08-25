package com.happymop.happymop.servicel;

import com.happymop.happymop.entity.Provider;
import com.happymop.happymop.entity.Review;
import com.happymop.happymop.entity.User;
import com.happymop.happymop.repository.ProviderRepository;
import com.happymop.happymop.repository.ReviewRepository;
import com.happymop.happymop.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepo;
    private final UserRepository userRepo;
    private final ProviderRepository providerRepo;

    public List<Review> getAllReviews() {
        return reviewRepo.findAll();
    }

    public Review getReviewById(Long id) {
        return reviewRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found with id: " + id));
    }

    public Review addReview(Long userId, Long providerId, Review review) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found: " + userId));
        Provider provider = providerRepo.findById(providerId)
                .orElseThrow(() -> new RuntimeException("Provider not found: " + providerId));

        review.setUser(user);
        review.setProvider(provider);
        review.setReviewDate(LocalDateTime.now());

        return reviewRepo.save(review);
    }

    public void deleteReview(Long id) {
        if (!reviewRepo.existsById(id)) {
            throw new RuntimeException("Review not found with id: " + id);
        }
        reviewRepo.deleteById(id);
    }
}
