package store_rating_system.Example.service;

import store_rating_system.Example.entity.Rating;
import store_rating_system.Example.entity.Store;
import store_rating_system.Example.entity.User;

import store_rating_system.Example.repository.RatingRepository;
import store_rating_system.Example.repository.StoreRepository;
import store_rating_system.Example.repository.UserRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RatingService {

    private final RatingRepository ratingRepository;
    private final UserRepository userRepository;
    private final StoreRepository storeRepository;

    public Rating submitRating(
            Long userId,
            Long storeId,
            Integer value) {

        User user =
                userRepository.findById(userId)
                        .orElseThrow();

        Store store =
                storeRepository.findById(storeId)
                        .orElseThrow();

        Rating rating = new Rating();

        rating.setUser(user);
        rating.setStore(store);
        rating.setRatingValue(value);

        return ratingRepository.save(rating);
    }
}