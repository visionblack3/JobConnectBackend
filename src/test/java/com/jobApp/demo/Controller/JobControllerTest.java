package com.jobApp.demo.Controller;

import com.jobApp.demo.Model.JobPost;
import com.jobApp.demo.Model.User;
import com.jobApp.demo.Service.JobService;
import com.jobApp.demo.Service.SmsService;
import com.jobApp.demo.Service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(JobController.class)
public class JobControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private JobService jobService;

    @MockBean
    private SmsService smsService;

    @MockBean
    private UserService userService;

    @Test
    @WithMockUser
    public void testViewDashboard_ShouldReturnDashboardView() throws Exception {
        List<JobPost> jobs = new ArrayList<>();
        // Mock data
        jobs.add(new JobPost(1L, "Java Developer", "Spring Boot", 2, List.of("Java"), new User()));

        when(jobService.getAllJobs()).thenReturn(jobs);

        // CHANGED: Use /dashboard instead of /viewalljobs
        mockMvc.perform(get("/dashboard"))
                .andExpect(status().isOk())
                .andExpect(view().name("dashboard")) // Matches return "dashboard";
                .andExpect(model().attributeExists("jobList")); // Matches model.addAttribute("jobList", jobs);
    }

    @Test
    @WithMockUser
    public void testShowAddJobForm() throws Exception {
        mockMvc.perform(get("/addjob"))
                .andExpect(status().isOk())
                .andExpect(view().name("add-job"))
                .andExpect(model().attributeExists("jobPost"));
    }

    @Test
    @WithMockUser
    public void testSaveJob_Success() throws Exception {
        // Mocking userService to avoid NullPointerException during broadcast logic
        when(userService.getAllUsers()).thenReturn(new ArrayList<>());

        mockMvc.perform(post("/saveJob")
                        .param("profile", "Java Developer")
                        .param("description", "Spring Boot")
                        .param("exp", "2")
                        .param("techStack", "Java")
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/dashboard"));

        verify(jobService, times(1)).saveJob(any(JobPost.class));
    }
}