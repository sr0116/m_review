package com.imchobo.mreview.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.util.UriComponentsBuilder;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class PageRequestDTO {
  @Builder.Default
  private int page = 1;
  @Builder.Default
  private int size = 10;

  private  String type;
  private  String keyword;


  // 페이저블 타입으로 바꿈

  public Pageable getpageable(Sort sort){
    return  PageRequest.of(page -1, size, sort);
  }


  public String getQs() {
    UriComponentsBuilder builder = UriComponentsBuilder.fromPath("");
    builder.queryParam("size", size);
    builder.queryParam("type", type);
    builder.queryParam("keyword", keyword);
    return builder.build().toUriString();
  }

  public String getQs2() {
    UriComponentsBuilder builder = UriComponentsBuilder.fromPath("");
    builder.queryParam("size", size);
    builder.queryParam("page", page);
    builder.queryParam("type", type);
    builder.queryParam("keyword", keyword);
    return builder.build().toUriString();
  }
}
