package csd230.lab1.controllers;

public class LaptopNotFoundException extends RuntimeException {
    public LaptopNotFoundException(Long id) {
        super("Could not find laptop with ID: " + id);
    }
}