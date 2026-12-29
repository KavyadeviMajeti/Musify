package com.kavya.musify_api.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.kavya.musify_api.document.Album;
import com.kavya.musify_api.dto.AlbumListResponse;
import com.kavya.musify_api.dto.AlbumRequest;
import com.kavya.musify_api.repository.AlbumRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AlbumService {

    private final AlbumRepository albumRepository;
    private final Cloudinary cloudinary;

    public Album addAlbum(AlbumRequest request) throws IOException {

        //from DOCS we can see that clou.uploader().upload() returns a properties:key ie MAP ,key is always string but the values are diff type
        //for all types default parent class holder is Object class so we kept Value type as Object
        Map<String,Object> uploadResponse=cloudinary.uploader().upload(request.getImageFile().getBytes(), ObjectUtils.asMap("resource_type","image"));

        Album newAlbum=Album.builder()
                .id(request.getId())
                .name(request.getName())
                .desc(request.getDesc())
                .bgColor(request.getBgColor())
                .imageUrl(uploadResponse.get("secure_url").toString())
                //map contains properties,to get the value of certain property we use .get("property name") returns that property value
                //in Map value is stored of type Object,but we want string ,so we do toString()
                .build();

        return albumRepository.save(newAlbum);

    }


    public AlbumListResponse getAllAlbums() {
        return new AlbumListResponse(true,albumRepository.findAll());

    }

    public boolean removeAlbum(String id){
        Album album=albumRepository.findById(id).orElseThrow(()->new RuntimeException());
        albumRepository.delete(album);
        return true;
    }
}
