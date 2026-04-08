package main.najah.test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.api.DisplayName;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;

import main.najah.code.UserService;


@DisplayName("Tests User Service ")
@Execution(value = ExecutionMode.CONCURRENT)
public class TestUserService {

    UserService userService;

    @BeforeEach
    void setUp() {
        userService = new UserService();
    }
    
    @Test
    @DisplayName("Test Valid1 Email")
    void TC_Valid_Email() {
        assertTrue(userService.isValidEmail("jana@test.com"));
    }

    @Test
    @DisplayName("Test Invalid1 Email")
    void TC_Invalid1_Email() {
        assertFalse(userService.isValidEmail("janatestcom"));
    }
    @Test
    @DisplayName("Test Invalid2 Email ")
    void TC_Invalid2_Email() {
        assertFalse(userService.isValidEmail(null));
    }
    @Test
    @DisplayName("Test invalid3 email")
    void TC_Invalid3_Email() {
        assertFalse(userService.isValidEmail("jana@testcom"));
    }
    
    
    @Test
    @DisplayName("Test valid Authenticate ")
    void TC_Valid_Authenticate() {
        assertTrue(userService.authenticate("admin", "1234"));
    }
    
    @Test
    @DisplayName("Test invalid Authenticate ")
    void TC_Invalid_Authenticate() {
        assertFalse(userService.authenticate("user", "1234"));
        assertFalse(userService.authenticate("admin", "wrong"));
    }
    
    @Test
    @DisplayName("Test valid2 email ")
    void TC_Valid2_Email() {
        assertEquals(true, userService.isValidEmail("jana@test.com"));
    }
    
    @ParameterizedTest
    @ValueSource(strings = {"a@test.com", "jana@gmail.com", "user123@yahoo.com"})
    @DisplayName("Test multiple emails")
    void TC_Parameterized_ValidEmails(String email) {
        assertTrue(userService.isValidEmail(email));
    }
    
    @Test
    @Timeout(value = 1, unit = TimeUnit.SECONDS)
    @DisplayName("Test email timeout")
    void TC_EmailTimeout() {
        assertTrue(userService.isValidEmail("fast@test.com"));
    }
    
}



