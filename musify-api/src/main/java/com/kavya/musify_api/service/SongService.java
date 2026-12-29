package com.kavya.musify_api.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.kavya.musify_api.document.Song;
import com.kavya.musify_api.dto.SongListResponse;
import com.kavya.musify_api.dto.SongRequest;
import com.kavya.musify_api.repository.SongRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class SongService {

    private final SongRepository songRepository;
    private final Cloudinary cloudinary;

    public Song addSong(SongRequest request) throws IOException {

            // 1. uploading the audio and image files to cloudinary and storing their result(Map) in variables
             Map<String,Object> audioUploadResult=cloudinary.uploader().upload(request.getAudioFile().getBytes(), ObjectUtils.asMap("resource_type","video"));
             Map<String,Object> imageUploadResult=cloudinary.uploader().upload(request.getImageFile().getBytes(),ObjectUtils.asMap("resource_type","image"));

             //2.
            Double durationSeconds=(Double)audioUploadResult.get("duration");
            String duration=formatDuration(durationSeconds);

            //3.
            Song newSong=Song.builder()
                    .name(request.getName())
                    .desc(request.getDesc())
                    .album(request.getAlbum())
                    .image(imageUploadResult.get("secure_url").toString())
                    .file(audioUploadResult.get("secure_url").toString())
                    .duration(duration)
                    .build();

            return songRepository.save(newSong);


    }
    public String  formatDuration(Double durationSeconds){
        if(durationSeconds==null){
            return "0:00";
        }
        int minutes=(int)(durationSeconds/60);
        int seconds=(int)(durationSeconds%60);
        return String.format("%d:%02d",minutes,seconds);
    }

    public SongListResponse getAllSongs() {
        return new SongListResponse(true,songRepository.findAll());
    }

    public boolean removeSong(String id){
        Song song=songRepository.findById(id).orElseThrow(()->new RuntimeException("Song not found"));
        songRepository.delete(song);
        return true;
    }
}
