package org.goros.project_1.service;

import org.goros.project_1.dto.UserDTO;
import org.goros.project_1.request.UserRequest;
import org.goros.project_1.response.UserResponse;

import java.util.List;
import java.util.UUID;

public interface UserService {
    public int calculateAge(int birthYear);
    public int add(int a, int b);

    public List<UserDTO> getAllUsers();
    public UserResponse saveUser(UserRequest userRequest);
    public void deleteUser(UUID userId);

}
