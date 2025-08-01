package com.imchobo.mreview.service;

import com.imchobo.mreview.domain.dto.MovieDTO;
import com.imchobo.mreview.domain.dto.MovieImageDTO;
import com.imchobo.mreview.domain.entity.Movie;
import com.imchobo.mreview.domain.entity.MovieImage;

import java.util.HashMap;
import java.util.Map;

public  interface MovieImageService {
   default MovieImage toEntity(MovieImageDTO dto){
    return MovieImage.builder()
      .movie(Movie.builder().mno(dto.getMno()).build())
      .uuid(dto.getUuid())
      .path(dto.getPath())
      .imgName(dto.getOrigin())
      .build();

  }
}
