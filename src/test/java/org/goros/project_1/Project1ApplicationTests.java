package org.goros.project_1;

import org.goros.project_1.dto.UserDTO;
import org.goros.project_1.request.UserRequest;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.client.RestTestClient;

import java.util.List;
import java.util.UUID;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
class Project1ApplicationTests {
    @Autowired
    private RestTestClient restTestClient;

    private UUID testUserId;

    @BeforeEach
    void userSetup() {
        UserRequest userRequest = new UserRequest("Keo", "Vuththana", "vuththanakeo69@gmail.com", "Jerryjim@123");

        restTestClient.post().uri("/api/v1/user").body(userRequest).exchange().expectStatus().isCreated().expectBody(UserDTO.class).value(userDTO -> {
            Assertions.assertNotNull(userDTO.getUserId());
            Assertions.assertNotNull(userDTO.getFirstName());
            Assertions.assertNotNull(userDTO.getLastName());
            testUserId = userDTO.getUserId();
        });
    }

    @Test
    void shouldReturnAllUsers() {
        restTestClient.get().uri("/api/v1/users").exchange().expectStatus().isOk().expectBody().jsonPath("$").isArray().jsonPath("$[0]").isNotEmpty();



//    @Autowired
//    private UserService userService;
//
//    @Test
//    void shouldReturnGetAllUsers() {
//        List<UserDTO> results = userService.getAllUsers();
//
//        Assertions.assertNotNull(results);
    }

    @AfterEach
    void deleteCreatedUserAfterSetup() {
        restTestClient
                .delete()
                .uri("/api/v1/user/{user_id}", testUserId)
                .exchange()
                .expectStatus()
                .isOk();
    }
}
