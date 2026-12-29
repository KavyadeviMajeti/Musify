package com.kavya.musify_api.controller;

import com.kavya.musify_api.dto.AlbumListResponse;
import com.kavya.musify_api.dto.AlbumRequest;
import com.kavya.musify_api.repository.AlbumRepository;
import com.kavya.musify_api.service.AlbumService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import tools.jackson.databind.ObjectMapper;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/albums")
public class AlbumController {

    private final AlbumService albumService;
    private final AlbumRepository albumRepository;

    @PostMapping
    public ResponseEntity<?> addAlbum(@RequestPart("request") String request, @RequestPart("file")MultipartFile file){
        try{
            ObjectMapper objectMapper=new ObjectMapper();
            AlbumRequest albumRequest=objectMapper.readValue(request, AlbumRequest.class);
            albumRequest.setImageFile(file);
            return ResponseEntity.status(HttpStatus.CREATED).body(albumService.addAlbum(albumRequest));
        }
        catch(Exception e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }

    }

    @GetMapping
    public ResponseEntity<?> ListAlbums(){
        try{
            return ResponseEntity.ok(albumService.getAllAlbums());
        }
        catch(Exception e){
            return ResponseEntity.badRequest().body(new AlbumListResponse(false,null));
        }

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> removeAlbums(@PathVariable String id){
        try{
            boolean response= albumService.removeAlbum(id);
            if(response){
                return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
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
