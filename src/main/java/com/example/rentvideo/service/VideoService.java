package com.example.rentvideo.service;

import com.example.rentvideo.dto.VideoRequest;
import com.example.rentvideo.dto.VideoResponse;
import java.util.List;

public interface VideoService {
    List<VideoResponse> getAllVideos();
    VideoResponse createVideo(VideoRequest request);
    VideoResponse updateVideo(Long id, VideoRequest request);
    void deleteVideo(Long id);
    List<VideoResponse> getVideosByGenre(String genre);
}
