package com.example.rentvideo.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class VideoResponse {
    private Long id;
    private String title;
    private String director;
    private String genre;
    private boolean available;
}
