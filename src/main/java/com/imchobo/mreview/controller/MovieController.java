package com.imchobo.mreview.controller;

import com.imchobo.mreview.domain.dto.MovieDTO;
import com.imchobo.mreview.domain.dto.MovieImageDTO;
import com.imchobo.mreview.domain.dto.PageRequestDTO;
import com.imchobo.mreview.domain.dto.UploadResultDTO;
import com.imchobo.mreview.domain.entity.MovieImage;
import com.imchobo.mreview.repository.MovieRepository;
import com.imchobo.mreview.service.MovieService;
import lombok.Data;
import lombok.extern.log4j.Log4j2;
import net.coobird.thumbnailator.Thumbnails;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;


@Controller
@Data
@Log4j2
@RequestMapping("movie")
public class MovieController {

  private final MovieService movieService;

  @GetMapping("register")
  public void register(){

  }
  @PostMapping("register")
  public String register (MovieDTO movieDTO, RedirectAttributes redirectAttributes) {
    redirectAttributes.addFlashAttribute("msg", movieService.register(movieDTO));
//    log.info(movieDTO);
    return "redirect:/movie/register";
//    return null;

  }
  @GetMapping("list")
  public void list(@ModelAttribute("requestDto") PageRequestDTO dto, Model model, MovieImageDTO movieImageDTO){
//    PageRequestDTO<?, ?> dto = movieService.getList(pageRequestDTO);
//    log.info(dto)
    model.addAttribute("movies", movieService.getList(dto));


  }
  ///
  @GetMapping("read")
  public void read(@ModelAttribute("requestDto") PageRequestDTO dto, Model model, Long mno){
    log.info(mno);
    model.addAttribute("dto", movieService.get(mno));
//    model.addAttribute("pageDto", dto);
  }


//  @GetMapping("modify")
//  public void modify(@ModelAttribute("requestDto") PageRequestDTO dto, Model model, Long mno ){
//    model.addAttribute("dto", service.get(mno));
//
//  }
//  @PostMapping("modify")
//  public String modify( PageRequestDTO dto,BoardDTO boardDTO, Long mno, RedirectAttributes rttr){
//    service.modify(boardDTO);
//    rttr.addAttribute("mno", boardDTO.getmno());
//    rttr.addAttribute("page", dto.getPage());
//    rttr.addAttribute("size", dto.getSize());
//    rttr.addAttribute("type", dto.getType());
//    rttr.addAttribute("keyword", dto.getKeyword());
//    return "redirect:read";
////    model.addAttribute("pageDto", dto);
//  }
//  @PostMapping("remove")
//  public String remove( PageRequestDTO dto,BoardDTO boardDTO, Model model, Long mno, RedirectAttributes rttr){
//    service.remove(mno);

//    model.addAttribute("pageDto", dto);
//    rttr.addAttribute("msg", mno);
//    rttr.addAttribute("page", dto.getPage());
//    rttr.addAttribute("size", dto.getSize());
//
//    return "redirect:list";
//  }


}



