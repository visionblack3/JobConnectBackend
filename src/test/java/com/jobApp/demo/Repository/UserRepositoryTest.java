package com.jobApp.demo.Repository;

import com.jobApp.demo.Model.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.ANY)
public class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TestEntityManager entityManager; // FIXED: Added this to solve the entityManager error

    @Test
    public void testSaveAndFindByEmail() {
        // Arrange
        User user = new User();
        user.setEmail("candidate2025@jobconnect.com");
        user.setPassword("password123");
        user.setPhoneNumber("+919876543210");

        // Act
        userRepository.save(user);
        User found = userRepository.findByEmail("candidate2025@jobconnect.com");

        // Assert
        assertNotNull(found);
        assertEquals("password123", found.getPassword());
    }

    @Test
    public void testInvalidEmail_ShouldReturnNull() {
        // Act
        User found = userRepository.findByEmail("notfound@test.com");

        // Assert
        assertNull(found);
    }

    @Test
    public void testFindByEmail_Success() {
        // Arrange
        User user = new User();
        user.setEmail("test@batch2025.com");
        user.setPassword("pass123"); // Ensure all non-null fields are set

        // Use entityManager to persist directly to the test database
        entityManager.persist(user);
        entityManager.flush();

        // Act - FIXED: used 'userRepository' instead of 'userRepo'
        User found = userRepository.findByEmail("test@batch2025.com");

        // Assert
        assertNotNull(found);
        assertEquals("test@batch2025.com", found.getEmail());
    }
}