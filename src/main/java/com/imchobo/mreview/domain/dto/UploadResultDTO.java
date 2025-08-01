package com.imchobo.mreview.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.Arrays;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UploadResultDTO {
  private  String origin;
  private  String uuid;
  private  String path;

  public String getUrl() { // map.of
    //쿼리스트링으로 만드는게 좋음
    UriComponentsBuilder builder =  UriComponentsBuilder.newInstance();
    builder.queryParam("origin", origin);
    builder.queryParam("uuid", uuid);
    builder.queryParam("path", path);
    return builder.build().toUriString();
  }
  public String getThumb() { // map.of
    //쿼리스트링으로 만드는게 좋음
    UriComponentsBuilder builder =  UriComponentsBuilder.newInstance();
    builder.queryParam("origin", origin);
    builder.queryParam("uuid","s_" +  uuid);
    builder.queryParam("path", path);
    return builder.build().toUriString();

  }
}
