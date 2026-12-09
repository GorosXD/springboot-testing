package org.goros.project_1.service.impl;

import lombok.RequiredArgsConstructor;
import org.goros.project_1.dto.UserDTO;
import org.goros.project_1.repository.UserRepository;
import org.goros.project_1.request.UserRequest;
import org.goros.project_1.response.UserResponse;
import org.goros.project_1.service.UserService;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.ZoneId;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    @Override
    public int calculateAge(int birthYear) {
        Instant instant = Instant.now();
        return instant.atZone(ZoneId.systemDefault()).getYear() - birthYear;
    }

    @Override
    public int add(int a, int b) {
        return a + b;
    }

    @Override
    public List<UserDTO> getAllUsers() {
        return userRepository.findAll();
    }


    @Override
    public UserResponse saveUser(UserRequest userRequest) {
        UserDTO user = new UserDTO();

        user.setEmail(userRequest.getEmail());
        user.setFirstName(userRequest.getFirstName());
        user.setLastName(userRequest.getLastName());
        user.setPassword(userRequest.getPassword());

        userRepository.save(user);

        UserResponse userResponse = new UserResponse();

        userResponse.setUserId(user.getUserId());
        userResponse.setEmail(user.getEmail());
        userResponse.setFirstName(user.getFirstName());
        userResponse.setLastName(user.getLastName());
        return userResponse;
    }

    @Override
    public void deleteUser(UUID userId) {
        userRepository.findById(userId).ifPresent(userRepository::delete);
    }
}
