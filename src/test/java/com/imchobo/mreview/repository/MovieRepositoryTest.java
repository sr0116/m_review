package com.imchobo.mreview.repository;

import com.imchobo.mreview.domain.entity.Movie;
import com.imchobo.mreview.domain.entity.MovieImage;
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
public class MovieRepositoryTest {
  @Autowired
  private MovieRepository movieRepository;
  @Autowired
  private MovieImageRepository movieImageRepository;

  @Test
  public void testExist () {
    Assertions.assertNotNull(movieRepository);
    Assertions.assertNotNull(movieImageRepository);
  }

  @Test
  public  void testGetListPage(){
//    PageRequest pageRequest = PageRequest.of(0, 10 , Sort.by(Sort.Direction.DESC, "mno"));
//    Page<Object[]> result = movieRepository.getListPage(pageRequest);
//    log.info(result);
//    for (Object[] objects : result.getContent()) {
//      log.info(Arrays.toString(objects));
//    }
    movieRepository.getListPage(PageRequest.of(0, 10 , Sort.by(Sort.Direction.DESC, "mno"))).forEach(m -> log.info(Arrays.toString(m)));
  }

  @Test
  public void testGetMovieWithAll() {
    movieRepository.getMovieWithAll(100L).forEach(m -> log.info(Arrays.toString(m)));
  }

  @Test
  @Transactional
  public void insertMovies () {
    IntStream.rangeClosed(1,100).forEach(i -> {
      Movie movie =  Movie.builder().title("templates/movie" + i).build();
      movieRepository.save(movie);

      int count = new Random().nextInt(5) + 1;
      for (int j = 0; j < count; j++) {
        movieImageRepository.save(MovieImage.builder()
          .uuid(UUID.randomUUID().toString())
          .movie(movie)
          .imgName("test" + j + ".jpg")
          .build());
      }
    });
  }

}
