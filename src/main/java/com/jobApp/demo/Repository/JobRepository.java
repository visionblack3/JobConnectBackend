package com.jobApp.demo.Repository;

import com.jobApp.demo.Model.JobPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface JobRepository extends JpaRepository<JobPost, Long> {
    // This allows the searchJobs method in your Service to work
    List<JobPost> findByProfileContainingIgnoreCase(String profile);
}