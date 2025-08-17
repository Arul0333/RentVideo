package com.example.rentvideo.service;

import com.example.rentvideo.dto.VideoRequest;
import com.example.rentvideo.dto.VideoResponse;
import com.example.rentvideo.exception.VideoNotFoundException;
import com.example.rentvideo.model.Video;
import com.example.rentvideo.repository.VideoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VideoServiceImpl implements VideoService {

    private final VideoRepository videoRepository;

    @Override
    public List<VideoResponse> getAllVideos() {
        return videoRepository.findAll().stream()
                .map(v -> new VideoResponse(v.getId(), v.getTitle(), v.getDirector(), v.getGenre(), v.isAvailable()))
                .collect(Collectors.toList());
    }

    @Override
    public VideoResponse createVideo(VideoRequest request) {
        Video video = Video.builder()
                .title(request.getTitle())
                .director(request.getDirector())
                .genre(request.getGenre())
                .available(true)
                .build();
        videoRepository.save(video);
        return new VideoResponse(video.getId(), video.getTitle(), video.getDirector(), video.getGenre(), video.isAvailable());
    }

    @Override
    public VideoResponse updateVideo(Long id, VideoRequest request) {
        Video video = videoRepository.findById(id)
                .orElseThrow(() -> new VideoNotFoundException("Video not found with id " + id));
        video.setTitle(request.getTitle());
        video.setDirector(request.getDirector());
        video.setGenre(request.getGenre());
        videoRepository.save(video);
        return new VideoResponse(video.getId(), video.getTitle(), video.getDirector(), video.getGenre(), video.isAvailable());
    }

    @Override
    public void deleteVideo(Long id) {
        Video video = videoRepository.findById(id)
                .orElseThrow(() -> new VideoNotFoundException("Video not found with id " + id));
        videoRepository.delete(video);
    }

    @Override
    public List<VideoResponse> getVideosByGenre(String genre) {
        return videoRepository.findByGenre(genre).stream()
                .map(v -> new VideoResponse(
                        v.getId(),
                        v.getTitle(),
                        v.getDirector(),
                        v.getGenre(),
                        v.isAvailable()
                ))
                .collect(Collectors.toList());
    }

}
