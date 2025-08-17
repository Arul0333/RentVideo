package com.example.rentvideo.repository;

import com.example.rentvideo.model.Rental;
import com.example.rentvideo.model.RentalStatus;
import com.example.rentvideo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RentalRepository extends JpaRepository<Rental, Long> {
    long countByUserAndStatus(User user, RentalStatus status);
    List<Rental> findByUserAndStatus(User user, RentalStatus status);
}
