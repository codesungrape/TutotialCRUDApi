package com.amigoscode.Tutorial.Repositories;

import com.amigoscode.Tutorial.Models.SoftwareEngineer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SoftwareEngineerRepository
        extends JpaRepository<SoftwareEngineer, Integer> {
}
