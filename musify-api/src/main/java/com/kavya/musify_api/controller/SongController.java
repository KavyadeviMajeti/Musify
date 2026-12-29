package com.kavya.musify_api.controller;

import com.kavya.musify_api.dto.SongListResponse;
import com.kavya.musify_api.dto.SongRequest;
import com.kavya.musify_api.service.SongService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import tools.jackson.databind.ObjectMapper;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/songs")
public class SongController {

    private final SongService songService;

    @PostMapping
    public ResponseEntity<?> addSong(@RequestPart("request") String request,
                                     @RequestPart("audio") MultipartFile audioFile,
                                     @RequestPart("image") MultipartFile imageFile){
            try{
                ObjectMapper objectMapper=new ObjectMapper();
                SongRequest songRequest=objectMapper.readValue(request, SongRequest.class);
                songRequest.setAudioFile(audioFile);
                songRequest.setImageFile(imageFile);

                return ResponseEntity.status(HttpStatus.CREATED).body(songService.addSong(songRequest));

            }


            catch(Exception e){
                return ResponseEntity.badRequest().body(e.getMessage());
           }
    }

    @GetMapping
    public ResponseEntity<?> listSongs(){

        try{
            return ResponseEntity.ok(songService.getAllSongs());
        }
        catch(Exception e){
            return ResponseEntity.ok(new SongListResponse(false,null));
        }

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> removeSong(@PathVariable String id){
        Boolean removed=songService.removeSong(id);
        try{
            if(removed){
                return ResponseEntity.noContent().build();

            }
            else{
                return ResponseEntity.badRequest().build();
            }
        }
        catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }

    }
}
