package org.nelson.orderapp.Service;

import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.nelson.orderapp.data.model.User;
import org.nelson.orderapp.data.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;
import static org.mockito.ArgumentMatchers.any;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;

@ExtendWith(MockitoExtension.class)

class UserServiceTest {

    @Mock
    UserRepository userRepository;

    @InjectMocks
    UserService userService;
    @Test
    void testThatUserCanLogin() {
        String name = "Nelson";
        String password = "u4urwee84";
        when(userRepository.findByNameAndPassword(name, password))
                .thenReturn(Optional.of(new User(name, password)));
        User result = userService.login( name, password);
        assertNotNull(result);
        assertEquals(name, result.getName());
        assertEquals(password, result.getPassword());
    }

    @Test
    void testThatUserCanRegister(){
        User user = new User("Nelson","u4urwee84", "nebenezer86@gmail.com");

        when(userRepository.save(any(User.class))).thenReturn(user);

        User result = userService.register("Nelson", "u4urwee84", "nebenezer86@gmail.com");

        assertNotNull(result);
        assertEquals("Nelson", result.getName());
        assertEquals("u4urwee84", result.getPassword());
        assertEquals("nebenezer86@gmail.com", result.getEmail());
        verify(userRepository,times(1)).save(any(User.class));
    }
//    @Test
//    void testThatUserCannotRegisterWithNullName(){
//
//    }
}