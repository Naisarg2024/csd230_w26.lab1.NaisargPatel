package csd230.lab1.controllers;

import csd230.lab1.entities.DiscMagEntity;
import csd230.lab1.repositories.DiscMagEntityRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "DiscMag REST API", description = "JSON API for managing disc magazines")
@RestController
@RequestMapping("/api/rest/discmags")
@CrossOrigin(origins = "*")
public class DiscMagRestController {

    private final DiscMagEntityRepository discMagRepository;

    public DiscMagRestController(DiscMagEntityRepository discMagRepository) {
        this.discMagRepository = discMagRepository;
    }

    @Operation(summary = "Get all disc magazines as JSON")
    @ApiResponse(responseCode = "200", description = "Disc magazines retrieved successfully")
    @GetMapping
    public List<DiscMagEntity> all() {
        return discMagRepository.findAll();
    }

    @Operation(summary = "Get a single disc magazine by ID")
    @ApiResponse(responseCode = "200", description = "Disc magazine found and returned")
    @ApiResponse(responseCode = "404", description = "Disc magazine not found")
    @GetMapping("/{id}")
    public DiscMagEntity getDiscMag(@PathVariable Long id) {
        return discMagRepository.findById(id)
                .orElseThrow(() -> new DiscMagNotFoundException(id));
    }

    @Operation(summary = "Create a new disc magazine")
    @ApiResponse(responseCode = "200", description = "Disc magazine created successfully")
    @PostMapping
    public DiscMagEntity newDiscMag(@RequestBody DiscMagEntity newDiscMag) {
        return discMagRepository.save(newDiscMag);
    }

    @Operation(summary = "Update a disc magazine")
    @ApiResponse(responseCode = "200", description = "Disc magazine updated successfully")
    @ApiResponse(responseCode = "404", description = "Disc magazine not found")
    @PutMapping("/{id}")
    public DiscMagEntity replaceDiscMag(@RequestBody DiscMagEntity newDiscMag, @PathVariable Long id) {
        return discMagRepository.findById(id)
                .map(dm -> {
                    dm.setTitle(newDiscMag.getTitle());
                    dm.setPrice(newDiscMag.getPrice());
                    dm.setCopies(newDiscMag.getCopies());
                    return discMagRepository.save(dm);
                })
                .orElseThrow(() -> new DiscMagNotFoundException(id));
    }

    @Operation(summary = "Delete a disc magazine")
    @ApiResponse(responseCode = "200", description = "Disc magazine deleted successfully")
    @ApiResponse(responseCode = "404", description = "Disc magazine not found")
    @DeleteMapping("/{id}")
    public void deleteDiscMag(@PathVariable Long id) {
        DiscMagEntity dm = discMagRepository.findById(id)
                .orElseThrow(() -> new DiscMagNotFoundException(id));
        discMagRepository.delete(dm);
    }
}