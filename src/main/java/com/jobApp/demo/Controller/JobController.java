package com.jobApp.demo.Controller;

import com.jobApp.demo.Model.JobPost;
import com.jobApp.demo.Model.User;
import com.jobApp.demo.Service.JobService;
import com.jobApp.demo.Service.SmsService;
import com.jobApp.demo.Service.NotificationTemplates;
import com.jobApp.demo.Service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // Changed from @Controller
@RequestMapping("/api") // Universal prefix for your API
@CrossOrigin(origins = "https://jobconnectweb.netlify.app/") // Allows Netlify to connect (replace * with your Netlify URL later)
public class JobController {

    @Autowired
    private UserService userService;

    @Autowired
    private JobService service;

    @Autowired
    private SmsService smsService;

    // GET all jobs for the dashboard
    @GetMapping("/jobs")
    public List<JobPost> getAllJobs(@RequestParam(value = "keyword", required = false) String keyword) {
        if (keyword != null && !keyword.trim().isEmpty()) {
            return service.searchJobs(keyword);
        }
        return service.getAllJobs();
    }

    // DELETE a job
    @DeleteMapping("/job/{id}")
    public ResponseEntity<String> deleteJob(@PathVariable Long id) {
        try {
            JobPost job = service.getJobById(id);
            String profileName = job.getProfile();
            User user = job.getPostedBy();

            String userPhone = (user != null && user.getPhoneNumber() != null)
                    ? user.getPhoneNumber() : "+917695954698";

            service.deleteJob(id);

            String msg = NotificationTemplates.jobDeleted(profileName);
            smsService.send(userPhone, msg);

            return ResponseEntity.ok("Job deleted successfully");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error deleting job");
        }
    }

    // POST a new job
    @PostMapping("/saveJob")
    public ResponseEntity<String> saveJob(@Valid @RequestBody JobPost jobPost) {
        // @RequestBody is essential to read the JSON from your JS
        service.saveJob(jobPost);

        try {
            List<User> allUsers = userService.getAllUsers();
            String alertMsg = "New Job Alert: " + jobPost.getProfile() + " is now live!";

            for (User user : allUsers) {
                if (user.getPhoneNumber() != null && !user.getPhoneNumber().trim().isEmpty()) {
                    smsService.send(user.getPhoneNumber(), alertMsg);
                }
            }
            return ResponseEntity.ok("Job posted and notifications sent.");
        } catch (Exception e) {
            return ResponseEntity.ok("Job posted, but SMS failed.");
        }
    }
}