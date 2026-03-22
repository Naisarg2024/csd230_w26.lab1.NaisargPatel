package csd230.lab1.controllers;

import csd230.lab1.entities.PhoneEntity;
import csd230.lab1.repositories.PhoneEntityRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Phone REST API", description = "JSON API for managing phones")
@RestController
@RequestMapping("/api/rest/phones")
@CrossOrigin(origins = "*")
public class PhoneRestController {

    private final PhoneEntityRepository phoneRepository;

    public PhoneRestController(PhoneEntityRepository phoneRepository) {
        this.phoneRepository = phoneRepository;
    }

    @Operation(summary = "Get all phones as JSON")
    @ApiResponse(responseCode = "200", description = "Phones retrieved successfully")
    @GetMapping
    public List<PhoneEntity> all() {
        return phoneRepository.findAll();
    }

    @Operation(summary = "Get a single phone by ID")
    @ApiResponse(responseCode = "200", description = "Phone found and returned")
    @ApiResponse(responseCode = "404", description = "Phone not found")
    @GetMapping("/{id}")
    public PhoneEntity getPhone(@PathVariable Long id) {
        return phoneRepository.findById(id)
                .orElseThrow(() -> new PhoneNotFoundException(id));
    }

    @Operation(summary = "Create a new phone")
    @ApiResponse(responseCode = "200", description = "Phone created successfully")
    @PostMapping
    public PhoneEntity newPhone(@RequestBody PhoneEntity newPhone) {
        return phoneRepository.save(newPhone);
    }

    @Operation(summary = "Update a phone")
    @ApiResponse(responseCode = "200", description = "Phone updated successfully")
    @ApiResponse(responseCode = "404", description = "Phone not found")
    @PutMapping("/{id}")
    public PhoneEntity replacePhone(@RequestBody PhoneEntity newPhone, @PathVariable Long id) {
        return phoneRepository.findById(id)
                .map(p -> {
                    p.setTitle(newPhone.getTitle());
                    p.setPrice(newPhone.getPrice());
                    return phoneRepository.save(p);
                })
                .orElseThrow(() -> new PhoneNotFoundException(id));
    }

    @Operation(summary = "Delete a phone")
    @ApiResponse(responseCode = "200", description = "Phone deleted successfully")
    @ApiResponse(responseCode = "404", description = "Phone not found")
    @DeleteMapping("/{id}")
    public void deletePhone(@PathVariable Long id) {
        PhoneEntity phone = phoneRepository.findById(id)
                .orElseThrow(() -> new PhoneNotFoundException(id));
        phoneRepository.delete(phone);
    }
}