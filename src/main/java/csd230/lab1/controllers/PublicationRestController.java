package csd230.lab1.controllers;

import csd230.lab1.entities.PublicationEntity;
import csd230.lab1.repositories.PublicationEntityRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Publication REST API", description = "JSON API for managing publications")
@RestController
@RequestMapping("/api/rest/publications")
@CrossOrigin(origins = "*")
public class PublicationRestController {

    private final PublicationEntityRepository publicationRepository;

    public PublicationRestController(PublicationEntityRepository publicationRepository) {
        this.publicationRepository = publicationRepository;
    }

    @Operation(summary = "Get all publications as JSON")
    @ApiResponse(responseCode = "200", description = "Publications retrieved successfully")
    @GetMapping
    public List<PublicationEntity> all() {
        return publicationRepository.findAll();
    }

    @Operation(summary = "Get a single publication by ID")
    @ApiResponse(responseCode = "200", description = "Publication found and returned")
    @ApiResponse(responseCode = "404", description = "Publication not found")
    @GetMapping("/{id}")
    public PublicationEntity getPublication(@PathVariable Long id) {
        return publicationRepository.findById(id)
                .orElseThrow(() -> new PublicationNotFoundException(id));
    }

    @Operation(summary = "Create a new publication")
    @ApiResponse(responseCode = "200", description = "Publication created successfully")
    @PostMapping
    public PublicationEntity newPublication(@RequestBody PublicationEntity newPublication) {
        return publicationRepository.save(newPublication);
    }

    @Operation(summary = "Update a publication")
    @ApiResponse(responseCode = "200", description = "Publication updated successfully")
    @ApiResponse(responseCode = "404", description = "Publication not found")
    @PutMapping("/{id}")
    public PublicationEntity replacePublication(@RequestBody PublicationEntity newPublication, @PathVariable Long id) {
        return publicationRepository.findById(id)
                .map(pub -> {
                    pub.setTitle(newPublication.getTitle());
                    pub.setPrice(newPublication.getPrice());
                    pub.setCopies(newPublication.getCopies());
                    return publicationRepository.save(pub);
                })
                .orElseThrow(() -> new PublicationNotFoundException(id));
    }

    @Operation(summary = "Delete a publication")
    @ApiResponse(responseCode = "200", description = "Publication deleted successfully")
    @ApiResponse(responseCode = "404", description = "Publication not found")
    @DeleteMapping("/{id}")
    public void deletePublication(@PathVariable Long id) {
        PublicationEntity pub = publicationRepository.findById(id)
                .orElseThrow(() -> new PublicationNotFoundException(id));
        publicationRepository.delete(pub);
    }
}