package com.example.rentvideo.dto;

import com.example.rentvideo.model.RentalStatus;
import lombok.*;
import java.time.OffsetDateTime;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class RentalResponse {
    private Long id;
    private Long videoId;
    private String videoTitle;
    private OffsetDateTime rentedAt;
    private OffsetDateTime dueAt;
    private OffsetDateTime returnedAt;
    private RentalStatus status;
}
