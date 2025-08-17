package com.example.rentvideo.service;

import com.example.rentvideo.dto.VideoRequest;
import com.example.rentvideo.dto.VideoResponse;
import com.example.rentvideo.model.Video;
import com.example.rentvideo.repository.VideoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VideoServiceImpl implements VideoService {

    private final VideoRepository repo;

    @Override
    public List<VideoResponse> listAvailable() {
        return repo.findByAvailableTrue().stream()
                .map(v -> new VideoResponse(
                        v.getId(),
                        v.getTitle(),
                        v.getDirector(),
                        v.getGenre(),
                        v.isAvailable()
                ))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public Video create(VideoRequest r) {
        Video v = Video.builder()
                .title(r.getTitle())
                .director(r.getDirector())
                .genre(r.getGenre())
                .available(true)
                .build();
        return repo.save(v);
    }

    @Override
    public Video getOrThrow(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Video not found"));
    }

    @Override
    @Transactional
    public Video update(Long id, VideoRequest r) {
        Video v = getOrThrow(id);
        v.setTitle(r.getTitle());
        v.setDirector(r.getDirector());
        v.setGenre(r.getGenre());
        return repo.save(v);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        repo.delete(getOrThrow(id));
    }
}
