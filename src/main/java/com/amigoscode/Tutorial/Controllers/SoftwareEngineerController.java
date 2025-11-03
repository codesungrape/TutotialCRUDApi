package com.amigoscode.Tutorial.Controllers;

import com.amigoscode.Tutorial.Models.SoftwareEngineer;
import com.amigoscode.Tutorial.Services.SoftwareEngineerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/software-engineers")
public class SoftwareEngineerController {

    private final SoftwareEngineerService softwareEngineerService;

    public SoftwareEngineerController(SoftwareEngineerService softwareEngineerService) {
        this.softwareEngineerService = softwareEngineerService;
    }

    // GET all
    @GetMapping
    public List<SoftwareEngineer> getEngineers() {
        return softwareEngineerService.getAllSoftwareEngineers(

        );
    }

    // GET item by ID
    @GetMapping("{id}")
    public SoftwareEngineer getEngineerById( @PathVariable Integer id) {
        return softwareEngineerService.getSoftwareEngineerById(id);
    }

    // Add a new resource - CREATE
    @PostMapping
    public void addNewSoftwareEngineer(@RequestBody SoftwareEngineer softwareEngineer) {
        softwareEngineerService.insertSoftwareEngineer(softwareEngineer);
    }

    // DELETE a resource
    @DeleteMapping("{id}")
    public SoftwareEngineer deleteEngineerById(@PathVariable Integer id) {
        return softwareEngineerService.deleteSoftwareEngineerById(id);
    }

    //UPDATE a resource by ID
    @PutMapping("{id}")
    public SoftwareEngineer updateEngineerById(
            @PathVariable Integer id,
            @RequestBody SoftwareEngineer updatedEngineerDetails
            ) {
        return softwareEngineerService.updateSoftwareEngineerById(id, updatedEngineerDetails);
    }
}
