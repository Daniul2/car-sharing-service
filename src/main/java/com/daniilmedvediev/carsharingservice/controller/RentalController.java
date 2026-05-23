package com.daniilmedvediev.carsharingservice.controller;

import com.daniilmedvediev.carsharingservice.model.Rental;
import com.daniilmedvediev.carsharingservice.repository.RentalRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/rentals")
@RequiredArgsConstructor
public class RentalController {
    private final RentalRepository rentalRepository;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Rental createRental(@RequestBody Rental rental) {
        return rentalRepository.save(rental);
    }

    @GetMapping("/{id}")
    public Rental getRental(@PathVariable Long id) {
        return rentalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Rental not found: " + id));
    }

    @GetMapping("/user/{userId}")
    public List<Rental> getUserRentals(@PathVariable Long userId) {
        return rentalRepository.findAllByUserId(userId);
    }

    @PutMapping("/{id}/return")
    public Rental returnRental(@PathVariable Long id, @RequestBody Rental rental) {
        rental.setId(id);
        return rentalRepository.save(rental);
    }
}
