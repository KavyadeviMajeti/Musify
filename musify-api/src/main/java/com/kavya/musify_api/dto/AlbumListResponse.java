package com.kavya.musify_api.dto;

import com.kavya.musify_api.document.Album;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class AlbumListResponse {

    private boolean success;
    private List<Album> albums;
}
