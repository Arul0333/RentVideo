package com.example.rentvideo.controller;

import com.example.rentvideo.dto.RentalResponse;
import com.example.rentvideo.model.User;
import com.example.rentvideo.service.RentalService;
import com.example.rentvideo.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/videos")
public class RentalController {

    private final RentalService rentals;
    private final UserService users;

    public RentalController(RentalService rentals, UserService users) { this.rentals = rentals; this.users = users; }

    @PostMapping("/{videoId}/rent")
    public ResponseEntity<RentalResponse> rent(Authentication auth, @PathVariable Long videoId, @RequestParam(defaultValue = "7") int days) {
        User u = users.getByEmailOrThrow(auth.getName());
        return ResponseEntity.ok(rentals.rent(u, videoId, days));
    }

    @PostMapping("/{videoId}/return")
    public ResponseEntity<RentalResponse> returnVideo(Authentication auth, @PathVariable Long videoId) {
        User u = users.getByEmailOrThrow(auth.getName());
        return ResponseEntity.ok(rentals.returnRental(u, videoId));
    }

    @GetMapping("/my/rentals")
    public ResponseEntity<List<RentalResponse>> my(Authentication auth) {
        User u = users.getByEmailOrThrow(auth.getName());
        return ResponseEntity.ok(rentals.myActiveRentals(u));
    }
}
