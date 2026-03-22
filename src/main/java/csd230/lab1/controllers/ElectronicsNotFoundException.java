package csd230.lab1.controllers;

public class ElectronicsNotFoundException extends RuntimeException {
    public ElectronicsNotFoundException(Long id) {
        super("Could not find electronics with ID: " + id);
    }
}