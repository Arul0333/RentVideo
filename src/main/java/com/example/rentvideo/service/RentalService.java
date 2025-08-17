package com.example.rentvideo.service;

import com.example.rentvideo.dto.RentalResponse;
import com.example.rentvideo.model.Rental;
import com.example.rentvideo.model.RentalStatus;
import com.example.rentvideo.model.User;
import com.example.rentvideo.model.Video;
import com.example.rentvideo.repository.RentalRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RentalService {
    private final RentalRepository rentals;
    private final VideoService videos;

    public RentalService(RentalRepository rentals, VideoService videos) { this.rentals = rentals; this.videos = videos; }

    @Transactional
    public RentalResponse rent(User user, Long videoId, int days) {
        long active = rentals.countByUserAndStatus(user, RentalStatus.ACTIVE);
        if (active >= 2) throw new IllegalStateException("Maximum 2 active rentals allowed");

        Video v = videos.getOrThrow(videoId);
        if (!v.isAvailable()) throw new IllegalStateException("Video not available");
        // mark not available since simple boolean
        v.setAvailable(false);

        OffsetDateTime now = OffsetDateTime.now();
        OffsetDateTime due = now.plus(days <= 0 ? 7 : days, ChronoUnit.DAYS);

        Rental r = Rental.builder().user(user).video(v).rentedAt(now).dueAt(due).status(RentalStatus.ACTIVE).build();
        rentals.save(r);

        return new RentalResponse(r.getId(), v.getId(), v.getTitle(), r.getRentedAt(), r.getDueAt(), r.getReturnedAt(), r.getStatus());
    }

    @Transactional
    public RentalResponse returnRental(User user, Long videoId) {
        // find user's active rental for the video
        List<Rental> active = rentals.findByUserAndStatus(user, RentalStatus.ACTIVE);
        Rental target = active.stream().filter(r -> r.getVideo().getId().equals(videoId)).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("No active rental for this video by user"));

        target.setStatus(RentalStatus.RETURNED);
        target.setReturnedAt(OffsetDateTime.now());

        Video v = target.getVideo();
        v.setAvailable(true);

        rentals.save(target);

        return new RentalResponse(target.getId(), v.getId(), v.getTitle(), target.getRentedAt(), target.getDueAt(), target.getReturnedAt(), target.getStatus());
    }

    public List<RentalResponse> myActiveRentals(User user) {
        return rentals.findByUserAndStatus(user, RentalStatus.ACTIVE).stream()
                .map(r -> new RentalResponse(r.getId(), r.getVideo().getId(), r.getVideo().getTitle(), r.getRentedAt(), r.getDueAt(), r.getReturnedAt(), r.getStatus()))
                .collect(Collectors.toList());
    }
}
