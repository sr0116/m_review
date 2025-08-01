package com.imchobo.mreview.lib;

import net.coobird.thumbnailator.Thumbnails;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

@SpringBootTest
public class ThumbnailTest {

  @Test
  public void testConvert()  throws IOException {
    BufferedImage originalImage = ImageIO.read(new File("C:\\Users\\tj\\test","puppy_character_512_fixed.png"));

    BufferedImage thumbnail = Thumbnails.of(originalImage)
      .size(200, 200)
      .asBufferedImage();

    ImageIO.write(thumbnail, "webp", new File("C:\\Users\\tj\\test", "output2.webp"));
  }

  // 원본 이미지 해상도 유지, 포맷 컨버트
  @Test
  public void testConvert2()  throws IOException {
    BufferedImage originalImage = ImageIO.read(new File("C:\\Users\\tj\\test","1718889054_sample_640×426.bmp"));
    ImageIO.write(originalImage, "webp", new File("C:\\Users\\tj\\test", "BMP 테스트.webp"));
  }
}
