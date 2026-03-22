package csd230.lab1.controllers;

import csd230.lab1.entities.MagazineEntity;
import csd230.lab1.repositories.MagazineEntityRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Magazine REST API", description = "JSON API for managing magazines")
@RestController
@RequestMapping("/api/rest/magazines")
@CrossOrigin(origins = "*")
public class MagazineRestController {

    private final MagazineEntityRepository magazineRepository;

    public MagazineRestController(MagazineEntityRepository magazineRepository) {
        this.magazineRepository = magazineRepository;
    }

    @Operation(summary = "Get all magazines as JSON")
    @ApiResponse(responseCode = "200", description = "Magazines retrieved successfully")
    @GetMapping
    public List<MagazineEntity> all() {
        return magazineRepository.findAll();
    }

    @Operation(summary = "Get a single magazine by ID")
    @ApiResponse(responseCode = "200", description = "Magazine found and returned")
    @ApiResponse(responseCode = "404", description = "Magazine not found")
    @GetMapping("/{id}")
    public MagazineEntity getMagazine(@PathVariable Long id) {
        return magazineRepository.findById(id)
                .orElseThrow(() -> new MagazineNotFoundException(id));
    }

    @Operation(summary = "Create a new magazine")
    @ApiResponse(responseCode = "200", description = "Magazine created successfully")
    @PostMapping
    public MagazineEntity newMagazine(@RequestBody MagazineEntity newMagazine) {
        return magazineRepository.save(newMagazine);
    }

    @Operation(summary = "Update a magazine")
    @ApiResponse(responseCode = "200", description = "Magazine updated successfully")
    @ApiResponse(responseCode = "404", description = "Magazine not found")
    @PutMapping("/{id}")
    public MagazineEntity replaceMagazine(@RequestBody MagazineEntity newMagazine, @PathVariable Long id) {
        return magazineRepository.findById(id)
                .map(mag -> {
                    mag.setTitle(newMagazine.getTitle());
                    mag.setPrice(newMagazine.getPrice());
                    mag.setCopies(newMagazine.getCopies());

                    try {
                        mag.getClass()
                                .getMethod("setOrderQty", Integer.class)
                                .invoke(mag, newMagazine.getClass().getMethod("getOrderQty").invoke(newMagazine));
                    } catch (Exception ignored) {}

                    return magazineRepository.save(mag);
                })
                .orElseThrow(() -> new MagazineNotFoundException(id));
    }

    @Operation(summary = "Delete a magazine")
    @ApiResponse(responseCode = "200", description = "Magazine deleted successfully")
    @ApiResponse(responseCode = "404", description = "Magazine not found")
    @DeleteMapping("/{id}")
    public void deleteMagazine(@PathVariable Long id) {
        MagazineEntity mag = magazineRepository.findById(id)
                .orElseThrow(() -> new MagazineNotFoundException(id));
        magazineRepository.delete(mag);
    }
}