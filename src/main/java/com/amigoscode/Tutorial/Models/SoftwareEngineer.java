package com.amigoscode.Tutorial.Models;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/// @Data is a shortcut annotation that combines:
/// - @Getter: for all fields
/// - @Setter: for all fields
/// - @ToString: a helpful toString() method
/// - @EqualsAndHashCode: a proper implementation of these methods
/// - @RequiredArgsConstructor: a constructor for final fields
///  * @AllArgsConstructor generates a constructor with one parameter for each field in your class.
///  * This is what replaces your public SoftwareEngineer(Integer id, String name, ...) constructor.
///   * @NoArgsConstructor will generate a constructor with no parameters.
///  * Many frameworks like Spring and Jackson (for JSON) need this to create objects.

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="employees")
public class SoftwareEngineer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private String techStack;
    @Column(columnDefinition = "TEXT")
    private String learningPathRecommendation;
}
