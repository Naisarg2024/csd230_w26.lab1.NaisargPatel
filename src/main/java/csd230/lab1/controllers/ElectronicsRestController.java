package csd230.lab1.controllers;

import csd230.lab1.entities.ElectronicsEntity;
import csd230.lab1.repositories.ElectronicsEntityRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Electronics REST API", description = "JSON API for managing electronics")
@RestController
@RequestMapping("/api/rest/electronics")
@CrossOrigin(origins = "*")
public class ElectronicsRestController {

    private final ElectronicsEntityRepository electronicsRepository;

    public ElectronicsRestController(ElectronicsEntityRepository electronicsRepository) {
        this.electronicsRepository = electronicsRepository;
    }

    @Operation(summary = "Get all electronics as JSON")
    @ApiResponse(responseCode = "200", description = "Electronics retrieved successfully")
    @GetMapping
    public List<ElectronicsEntity> all() {
        return electronicsRepository.findAll();
    }

    @Operation(summary = "Get a single electronics item by ID")
    @ApiResponse(responseCode = "200", description = "Electronics item found and returned")
    @ApiResponse(responseCode = "404", description = "Electronics item not found")
    @GetMapping("/{id}")
    public ElectronicsEntity getElectronics(@PathVariable Long id) {
        return electronicsRepository.findById(id)
                .orElseThrow(() -> new ElectronicsNotFoundException(id));
    }

    @Operation(summary = "Create a new electronics item")
    @ApiResponse(responseCode = "200", description = "Electronics item created successfully")
    @PostMapping
    public ElectronicsEntity newElectronics(@RequestBody ElectronicsEntity newElectronics) {
        return electronicsRepository.save(newElectronics);
    }

    @Operation(summary = "Update an electronics item")
    @ApiResponse(responseCode = "200", description = "Electronics item updated successfully")
    @ApiResponse(responseCode = "404", description = "Electronics item not found")
    @PutMapping("/{id}")
    public ElectronicsEntity replaceElectronics(@RequestBody ElectronicsEntity newElectronics, @PathVariable Long id) {
        return electronicsRepository.findById(id)
                .map(electronics -> {
                    newElectronics.setId(id);
                    return electronicsRepository.save(newElectronics);
                })
                .orElseThrow(() -> new ElectronicsNotFoundException(id));
    }

    @Operation(summary = "Delete an electronics item")
    @ApiResponse(responseCode = "200", description = "Electronics item deleted successfully")
    @ApiResponse(responseCode = "404", description = "Electronics item not found")
    @DeleteMapping("/{id}")
    public void deleteElectronics(@PathVariable Long id) {
        ElectronicsEntity electronics = electronicsRepository.findById(id)
                .orElseThrow(() -> new ElectronicsNotFoundException(id));
        electronicsRepository.delete(electronics);
    }
}