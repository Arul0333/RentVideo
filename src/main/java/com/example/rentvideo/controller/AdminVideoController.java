package com.example.rentvideo.controller;

import com.example.rentvideo.dto.VideoRequest;
import com.example.rentvideo.dto.VideoResponse;
import com.example.rentvideo.model.Video;
import com.example.rentvideo.service.VideoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/admin/videos")
public class AdminVideoController {
    private final VideoService svc;

    public AdminVideoController(VideoService svc) { this.svc = svc; }

    @PostMapping
    public ResponseEntity<VideoResponse> create(@Valid @RequestBody VideoRequest req) {
        Video v = svc.create(req);
        return ResponseEntity.ok(new VideoResponse(v.getId(), v.getTitle(), v.getDirector(), v.getGenre(), v.isAvailable()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<VideoResponse> update(@PathVariable Long id, @Valid @RequestBody VideoRequest req) {
        Video v = svc.update(id, req);
        return ResponseEntity.ok(new VideoResponse(v.getId(), v.getTitle(), v.getDirector(), v.getGenre(), v.isAvailable()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        svc.delete(id);
        return ResponseEntity.noContent().build();
    }
}
