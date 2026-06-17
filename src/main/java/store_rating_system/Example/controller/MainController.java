package store_rating_system.Example.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import store_rating_system.Example.dto.LoginRequest;
import store_rating_system.Example.dto.SignupRequest;
import store_rating_system.Example.entity.Rating;
import store_rating_system.Example.entity.Store;
import store_rating_system.Example.entity.User;
import store_rating_system.Example.service.RatingService;
import store_rating_system.Example.service.StoreService;
import store_rating_system.Example.service.UserService;
import store_rating_system.Example.repository.UserRepository;
import store_rating_system.Example.repository.StoreRepository;
import store_rating_system.Example.repository.RatingRepository;
import store_rating_system.Example.dto.DashboardResponse;
import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class MainController {

    private final UserService userService;
    private final StoreService storeService;
    private final RatingService ratingService;
    private final UserRepository userRepository;
    private final StoreRepository storeRepository;
    private final RatingRepository ratingRepository;
    // USER SIGNUP

    @PostMapping("/auth/login")
    public ResponseEntity<User> login(
            @RequestBody LoginRequest request){

        return ResponseEntity.ok(
                userService.login(request));
    }


    @PostMapping("/auth/signup")
    public ResponseEntity<User> signup(
            @RequestBody SignupRequest request) {

        return ResponseEntity.ok(
                userService.register(request)
        );
    }

    // ADD STORE

    @PostMapping("/stores")
    public Store addStore(
            @RequestBody Store store) {

        return storeService.addStore(store);
    }

    // GET ALL STORES

    @GetMapping("/stores")
    public List<Store> getStores() {

        return storeService.getAllStores();
    }

    // SUBMIT RATING

    @PostMapping("/ratings")
    public Rating submitRating(
            @RequestParam Long userId,
            @RequestParam Long storeId,
            @RequestParam Integer rating) {

        return ratingService.submitRating(
                userId,
                storeId,
                rating
        );
    }
    @GetMapping("/dashboard")
    public DashboardResponse dashboard() {

        return new DashboardResponse(
                userRepository.count(),
                storeRepository.count(),
                ratingRepository.count()
        );
    }

}