package com.jobApp.demo.Service;

import com.jobApp.demo.Model.JobPost;
import com.jobApp.demo.Repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class JobService {

    @Autowired
    private JobRepository repo;

    // Save job - in REST, the JobPost object comes from the @RequestBody
    public void saveJob(JobPost jobPost) {
        repo.save(jobPost);
    }

    // Returns all jobs as a List (which Spring converts to a JSON array)
    public List<JobPost> getAllJobs() {
        return repo.findAll();
    }

    // Search logic for the search bar in your dashboard
    public List<JobPost> searchJobs(String keyword) {
        return repo.findByProfileContainingIgnoreCase(keyword);
    }

    // Delete logic
    public void deleteJob(Long id) {
        repo.deleteById(id);
    }

    // Helper to find a single job (used before deleting to send SMS)
    public JobPost getJobById(Long id) {
        return repo.findById(id).orElseThrow(() ->
                new RuntimeException("Job not found with id: " + id));
    }
}