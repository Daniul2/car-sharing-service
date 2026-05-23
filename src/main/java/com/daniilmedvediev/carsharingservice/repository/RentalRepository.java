package com.daniilmedvediev.carsharingservice.repository;

import com.daniilmedvediev.carsharingservice.model.Rental;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RentalRepository extends JpaRepository<Rental, Long> {
    List<Rental> findAllByUserId(Long userId);

    List<Rental> findAllByStatusAndReturnDateBefore(Rental.Status status, LocalDateTime date);
}
