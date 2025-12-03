package org.nauka.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.nauka.model.dto.RegistrationRequest;
import org.nauka.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;
import static org.nauka.model.dto.RegistrationRequestTest.janRegistration;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    @Test
    void shouldAddNewUser_whenEmailNotExists() {
        RegistrationRequest request = janRegistration();
        when(userRepository.existsByEmail(request.getEmail())).thenReturn(false);
        when(passwordEncoder.encode(request.getPassword())).thenReturn("encodedPassword");

        userService.addNewUserToDb(request);

        verify(userRepository, times(1)).save(argThat(user ->
                user.getEmail().equals("jan@test.pl") &&
                        user.getPassword().equals("encodedPassword")
        ));
    }

    @Test
    void shouldThrowException_whenEmailAlreadyExists() {
        RegistrationRequest request = janRegistration();
        when(userRepository.existsByEmail(request.getEmail())).thenReturn(true);

        assertThrows(IllegalArgumentException.class, () -> userService.addNewUserToDb(request));
        verify(userRepository, never()).save(any());
    }
}