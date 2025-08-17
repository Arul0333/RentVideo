package com.example.rentvideo.controller;

import com.example.rentvideo.dto.VideoResponse;
import com.example.rentvideo.service.VideoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/videos")
public class VideoController {
    private final VideoService svc;

    public VideoController(VideoService svc) { this.svc = svc; }

    @GetMapping
    public ResponseEntity<List<VideoResponse>> list() {
        return ResponseEntity.ok(svc.listAvailable());
    }
}
