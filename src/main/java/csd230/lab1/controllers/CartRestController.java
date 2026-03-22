package csd230.lab1.controllers;

import csd230.lab1.entities.CartEntity;
import csd230.lab1.repositories.CartEntityRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Cart REST API", description = "JSON API for managing carts")
@RestController
@RequestMapping("/api/rest/carts")
@CrossOrigin(origins = "*")
public class CartRestController {

    private final CartEntityRepository cartRepository;

    public CartRestController(CartEntityRepository cartRepository) {
        this.cartRepository = cartRepository;
    }

    @Operation(summary = "Get all carts as JSON")
    @ApiResponse(responseCode = "200", description = "Carts retrieved successfully")
    @GetMapping
    public List<CartEntity> all() {
        return cartRepository.findAll();
    }

    @Operation(summary = "Get a single cart by ID")
    @ApiResponse(responseCode = "200", description = "Cart found and returned")
    @ApiResponse(responseCode = "404", description = "Cart not found")
    @GetMapping("/{id}")
    public CartEntity getCart(@PathVariable Long id) {
        return cartRepository.findById(id)
                .orElseThrow(() -> new CartNotFoundException(id));
    }

    @Operation(summary = "Create a new cart")
    @ApiResponse(responseCode = "200", description = "Cart created successfully")
    @PostMapping
    public CartEntity newCart(@RequestBody CartEntity newCart) {
        return cartRepository.save(newCart);
    }

    @Operation(summary = "Update or Replace a cart")
    @ApiResponse(responseCode = "200", description = "Cart updated successfully")
    @ApiResponse(responseCode = "404", description = "Cart not found")
    @PutMapping("/{id}")
    public CartEntity replaceCart(@RequestBody CartEntity newCart, @PathVariable Long id) {
        return cartRepository.findById(id)
                .map(cart -> {
                    try {
                        cart.getClass()
                                .getMethod("setUser", newCart.getClass().getMethod("getUser").getReturnType())
                                .invoke(cart, newCart.getClass().getMethod("getUser").invoke(newCart));
                    } catch (Exception ignored) {}

                    try {
                        cart.getClass()
                                .getMethod("setProducts", newCart.getClass().getMethod("getProducts").getReturnType())
                                .invoke(cart, newCart.getClass().getMethod("getProducts").invoke(newCart));
                    } catch (Exception ignored) {}

                    return cartRepository.save(cart);
                })
                .orElseThrow(() -> new CartNotFoundException(id));
    }

    @Operation(summary = "Delete a cart")
    @ApiResponse(responseCode = "200", description = "Cart deleted successfully")
    @ApiResponse(responseCode = "404", description = "Cart not found")
    @DeleteMapping("/{id}")
    public void deleteCart(@PathVariable Long id) {
        CartEntity cart = cartRepository.findById(id)
                .orElseThrow(() -> new CartNotFoundException(id));
        cartRepository.delete(cart);
    }
}