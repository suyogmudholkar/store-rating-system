package store_rating_system.Example.service;

import store_rating_system.Example.dto.LoginRequest;
import store_rating_system.Example.dto.SignupRequest;
import store_rating_system.Example.entity.Role;
import store_rating_system.Example.entity.User;
import store_rating_system.Example.repository.UserRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User register(SignupRequest request) {

        if(userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setAddress(request.getAddress());
        user.setPassword(request.getPassword());
        user.setRole(Role.USER);

        return userRepository.save(user);
    }
    public User login(LoginRequest request){

        User user = userRepository
                .findByEmail(request.getEmail())
                .orElseThrow(
                        () -> new RuntimeException(
                                "User Not Found"));

        if(!user.getPassword()
                .equals(request.getPassword())){

            throw new RuntimeException(
                    "Invalid Password");
        }

        return user;
    }
}