package com.imchobo.mreview.service;

import com.imchobo.mreview.domain.dto.PageRequestDTO;
import com.imchobo.mreview.domain.entity.Movie;
import com.imchobo.mreview.domain.entity.MovieImage;
import com.imchobo.mreview.repository.MovieImageRepository;
import com.imchobo.mreview.repository.MovieRepository;
import lombok.extern.log4j.Log4j2;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.Random;
import java.util.UUID;
import java.util.stream.IntStream;

@Log4j2
@SpringBootTest
public class MovieTest {
  @Autowired
  private MovieService movieService;

  @Test
  public void testExist () {
    movieService.getList(PageRequestDTO.builder().build()).getList().forEach(log::info);

  }

  @Test
  public void testGet(){
    Long mno = 100L;
    log.info(movieService.get(mno));
  }


}
