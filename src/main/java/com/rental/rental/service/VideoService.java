package com.rental.rental.service;

import com.rental.rental.entity.Video;
import com.rental.rental.repository.VideoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VideoService {

    @Autowired
    private VideoRepository videoRepository;

    public List<Video> getAll() {
        return videoRepository.findAll();
    }

    public Video save(Video video) {
        return videoRepository.save(video);
    }

    public Video update(Long id, Video video) {
        Video existing = videoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Video not found"));

        existing.setTitle(video.getTitle());
        existing.setDirector(video.getDirector());
        existing.setGenre(video.getGenre());

        return videoRepository.save(existing);
    }

    public void delete(Long id) {
        videoRepository.deleteById(id);
    }
}
