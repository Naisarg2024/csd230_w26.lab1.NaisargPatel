package csd230.lab1.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class RestExceptionHandler {

    @ExceptionHandler({
            BookNotFoundException.class,
            CartNotFoundException.class,
            DiscMagNotFoundException.class,
            ElectronicsNotFoundException.class,
            LaptopNotFoundException.class,
            MagazineNotFoundException.class,
            PhoneNotFoundException.class,
            ProductNotFoundException.class,
            PublicationNotFoundException.class,
            TicketNotFoundException.class,
            UserNotFoundException.class
    })
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleNotFound(RuntimeException ex) {
        return ex.getMessage();
    }
}