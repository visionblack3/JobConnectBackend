package com.jobApp.demo.Service;

import com.jobApp.demo.Model.JobPost;
import com.jobApp.demo.Repository.JobRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class JobServiceTest {

    @Mock
    private JobRepository jobRepo; // Correctly mock the JobRepo

    @InjectMocks
    private JobService jobService; // Inject into JobService

    @Test
    public void testGetJobById_Success() {
        // Arrange
        JobPost mockJob = new JobPost();
        mockJob.setId(1L);
        mockJob.setProfile("Java Developer");
        when(jobRepo.findById(1L)).thenReturn(Optional.of(mockJob));

        // Act
        JobPost result = jobService.getJobById(1L);

        // Assert
        assertNotNull(result);
        assertEquals("Java Developer", result.getProfile());
    }

    @Test
    public void testGetJobById_NotFound_ThrowsException() {
        // Arrange: Simulate the DB not finding the ID
        when(jobRepo.findById(999L)).thenReturn(Optional.empty());

        // Act & Assert: Verify that the service throws a RuntimeException
        Exception exception = assertThrows(RuntimeException.class, () -> {
            jobService.getJobById(999L);
        });

        // Verify the error message matches your Service logic
        assertEquals("Job not found with id: 999", exception.getMessage());

        verify(jobRepo, times(1)).findById(999L);
    }

    @Test
    public void testDeleteJob_VerifyCall() {
        // Act
        jobService.deleteJob(1L);

        // Assert
        verify(jobRepo, times(1)).deleteById(1L);
    }
}