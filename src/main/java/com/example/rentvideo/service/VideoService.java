package com.example.rentvideo.service;

import com.example.rentvideo.dto.VideoRequest;
import com.example.rentvideo.dto.VideoResponse;
import com.example.rentvideo.model.Video;

import java.util.List;

public interface VideoService {
    List<VideoResponse> listAvailable();
    Video create(VideoRequest r);
    Video getOrThrow(Long id);
    Video update(Long id, VideoRequest r);
    void delete(Long id);
}
