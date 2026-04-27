package com.jobApp.demo.Model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Entity
@NoArgsConstructor
public class JobPost {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Job profile cannot be empty")
    @Size(min = 3, max = 50, message = "Profile title should be 3-50 characters")
    private String profile;

    @NotBlank(message = "Description is required")
    private String description;

    public JobPost(Long id, String profile, String description, int exp, List<String> techStack, User postedBy) {
        this.id = id;
        this.profile = profile;
        this.description = description;
        this.exp = exp;
        this.techStack = techStack;
        this.postedBy = postedBy;
    }

    @Min(value = 0, message = "Experience cannot be negative")
    @Max(value = 40, message = "Experience is too high")
    private int exp;

    @ElementCollection
    @CollectionTable(name = "job_tech_stack", joinColumns = @JoinColumn(name = "job_id"))
    @Column(name = "technology")
    @NotEmpty(message = "Please add at least one technology")
    private List<String> techStack;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"}) // Handles database "lazy" loading// Creates a foreign key column in your MySQL table
    private User postedBy;
}