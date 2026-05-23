package com.daniilmedvediev.carsharingservice.repository;

import com.daniilmedvediev.carsharingservice.model.Car;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarRepository extends JpaRepository<Car, Long> {
    List<Car> findAllByStatus(Car.Status status);
}
