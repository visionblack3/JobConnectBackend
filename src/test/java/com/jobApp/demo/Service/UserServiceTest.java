package com.jobApp.demo.Service;

import com.jobApp.demo.Model.JobPost;
import com.jobApp.demo.Model.User;
import com.jobApp.demo.Repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private UserRepository repo;



    @InjectMocks
    private UserService userService;

    private User testUser;

    @BeforeEach
    void setUp() {
        testUser = new User();
        testUser.setEmail("test@batch2025.com");
        testUser.setPassword("securePass123");
        testUser.setPhoneNumber("+917695954698");
    }

    // --- POSITIVE TESTS ---

    @Test
    public void testRegisterUser_ShouldSaveToRepo() {
        userService.registerUser(testUser);
        verify(repo, times(1)).save(testUser);
    }

    @Test
    public void testLoginCheck_Success() {
        when(repo.findByEmail("test@batch2025.com")).thenReturn(testUser);
        User result = userService.loginCheck("test@batch2025.com", "securePass123");

        assertNotNull(result);
        assertEquals("test@batch2025.com", result.getEmail());
    }

    // --- NEGATIVE TESTS (This is what improves your JaCoCo Score!) ---

    @Test
    public void testLoginCheck_UserNotFound_ReturnsNull() {
        // Covers the "if (user == null)" branch
        when(repo.findByEmail("nonexistent@test.com")).thenReturn(null);

        User result = userService.loginCheck("nonexistent@test.com", "anyPass");

        assertNull(result);
        verify(repo, times(1)).findByEmail("nonexistent@test.com");
    }

    @Test
    public void testLoginCheck_WrongPassword_ReturnsNull() {
        // Covers the "if (!password.equals(user.getPassword()))" branch
        when(repo.findByEmail("test@batch2025.com")).thenReturn(testUser);

        User result = userService.loginCheck("test@batch2025.com", "wrongPass123");

        assertNull(result);
    }

    @Test
    public void testGetAllUsers_EmptyList_ReturnsEmpty() {
        // Covers the scenario where no users are registered yet
        when(repo.findAll()).thenReturn(Collections.emptyList());

        List<User> result = userService.getAllUsers();

        assertTrue(result.isEmpty());
        assertEquals(0, result.size());
    }
}