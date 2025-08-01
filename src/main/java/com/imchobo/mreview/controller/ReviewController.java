package com.imchobo.mreview.controller;

import com.imchobo.mreview.domain.dto.MovieDTO;
import com.imchobo.mreview.domain.dto.MovieImageDTO;
import com.imchobo.mreview.domain.dto.PageRequestDTO;
import com.imchobo.mreview.domain.dto.ReviewDTO;
import com.imchobo.mreview.service.MovieService;
import com.imchobo.mreview.service.ReviewService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Data;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Data
@RestController
@RequestMapping("review")
@Tag(name = "Review API", description = "영화와 관계된 리뷰를 작성할 수 있는 요청 클래스")
public class ReviewController {
  private final ReviewService service;

  @Operation(summary = "영화 하나에 작성된 리뷰를 조회하는 호출", description = "필수 파라미터 : 영화번호(mno)")
  @GetMapping("{mno}/all")
  public ResponseEntity<?> list(@PathVariable Long mno) {
    return ResponseEntity.ok(service.getListWithMovie(mno));
  }

  @Operation(summary = "영화 하나에 리뷰 작성", description = "필수 파라미터 : 영화번호(mno)")
  @PostMapping("{mno}")
  public ResponseEntity<?> create(@PathVariable Long mno, @RequestBody ReviewDTO dto) {
    return ResponseEntity.ok(service.register(dto));
  }

  @PutMapping("{mno}/{reviewnum}")
  public ResponseEntity<?> update(@PathVariable Long mno, @PathVariable Long reviewnum, @RequestBody ReviewDTO dto) {
    service.modify(dto);
    return ResponseEntity.ok(reviewnum);
  }

  @DeleteMapping("{mno}/{reviewnum}")
  public ResponseEntity<?> delete(@PathVariable Long mno, @PathVariable Long reviewnum) {
    service.remove(reviewnum);
    return ResponseEntity.ok(reviewnum);
  }

}



