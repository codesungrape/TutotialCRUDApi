package com.amigoscode.Tutorial.Services;

import com.amigoscode.Tutorial.Models.SoftwareEngineer;
import com.amigoscode.Tutorial.Repositories.SoftwareEngineerRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SoftwareEngineerService {

    private final SoftwareEngineerRepository softwareEngineerRepository;
    private final AiService aiService;

    public SoftwareEngineerService(SoftwareEngineerRepository softwareEngineerRepository, AiService aiService) {
        this.softwareEngineerRepository = softwareEngineerRepository;
        this.aiService = aiService;
    }

    public List<SoftwareEngineer> getAllSoftwareEngineers() {
        return softwareEngineerRepository.findAll();
    }

    public SoftwareEngineer getSoftwareEngineerById(Integer id) {
        return softwareEngineerRepository.findById(id)
        .orElseThrow(() -> new IllegalStateException( id + " not found" ));
    }

    public void insertSoftwareEngineer(SoftwareEngineer softwareEngineer) {
        // Inside SoftwareEngineerService.java in the insertSoftwareEngineer method

        String prompt = """
        You are a senior software developer acting as a mentor.
        Your goal is to provide a concrete, actionable starting guide for a junior developer named %s, who is learning the following technologies: "%s".
        
        Generate a response structured exactly like this, providing specific and real examples:
        
        ---
        
        ### Starting Guide for %s ###
        
        Here is a guide to get you started with %s.
        
        #### 1. Foundational Concepts to Master
        *   **For [.NET]:** Briefly explain two critical concepts and provide a small, simple C# code example. For instance, explain Dependency Injection.
        *   **For [GoLang]:** Briefly explain two critical concepts and provide a small, simple Go code example. For instance, explain Goroutines.
        
        #### 2. Recommended Learning Resources
        *   **Book:** Recommend one specific, highly-rated book for one of the technologies (e.g., "Head First C#"). Provide the author's name.
        *   **Online Course:** Recommend one specific, popular course from a platform like Udemy, Coursera, or Pluralsight (e.g., "Go: The Complete Developer's Guide" by Stephen Grider).
        
        #### 3. Your First Mini-Project
        *   Suggest a simple but practical project idea that combines both technologies. For example, "Create a simple REST API in GoLang that performs CRUD operations, and a .NET console application that consumes this API."
        
        ---
        """.formatted(
                softwareEngineer.getName(),
                softwareEngineer.getTechStack(),
                softwareEngineer.getName(), // Name is used twice
                softwareEngineer.getTechStack() // Tech stack is used twice
        );
        String chatResponse = aiService.chat(prompt);
        softwareEngineer.setLearningPathRecommendation(chatResponse);
        softwareEngineerRepository.save(softwareEngineer);
    }


    public SoftwareEngineer deleteSoftwareEngineerById(Integer id) {
        SoftwareEngineer engineer = softwareEngineerRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException( id + " not found"));
        softwareEngineerRepository.deleteById(id);

        return engineer;
    }

    @Transactional
    public SoftwareEngineer updateSoftwareEngineerById(
            Integer id,
            SoftwareEngineer updatedEngineerDetails
    ) {
        // 1. Find the existing engineer in the database
        SoftwareEngineer existingEngineer = softwareEngineerRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException( "Software engineer with id " + id + " not found"));

        // 2. Modify: Update the fields + good practice to check for nulls
        if (updatedEngineerDetails.getName() != null) {
            existingEngineer.setName(updatedEngineerDetails.getName());
        }
        if (updatedEngineerDetails.getTechStack() != null) {
            existingEngineer.setTechStack(updatedEngineerDetails.getTechStack());
        }

        // 3. Save the updated engineer back to database
        // Because 'existingEngineer' has an ID, JPA will perform an UPDATE, not an INSERT
        return softwareEngineerRepository.save(existingEngineer);

    }

}
