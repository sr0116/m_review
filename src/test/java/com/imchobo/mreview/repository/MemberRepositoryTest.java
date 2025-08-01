package com.imchobo.mreview.repository;

import com.imchobo.mreview.domain.entity.Member;
import com.imchobo.mreview.domain.entity.Movie;
import com.imchobo.mreview.domain.entity.MovieImage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Commit;
import org.springframework.transaction.annotation.Transactional;

import java.util.Random;
import java.util.UUID;
import java.util.stream.IntStream;

@SpringBootTest
public class MemberRepositoryTest {
  @Autowired
  private MemberRepository memberRepository;
  @Autowired
  private ReviewRepository reviewRepository;


  @Test
  public void testExist () {
    Assertions.assertNotNull(memberRepository);
  }

//  @Test
  @Transactional
  public void insertMember() {
    IntStream.rangeClosed(1,100).forEach(i -> {
      Member member =  Member.builder()
        .email("r" + i + "@zerock.org")
        .pw("1111")
        .nickname("reviewr" + i).build();
      memberRepository.save(member);

      int count = new Random().nextInt(5) + 1;
      for (int j = 0; j < count; j++) {
        memberRepository.save(Member.builder().email("r" + i + "@zerock.org")
          .pw("1111")
          .nickname("reviewer" + i).build());
      }
    });
  }
  @Test
  @Transactional
  @Commit
  public void testDeleteByMemberMid() {
    Long mid = 27L;
//    reviewRepository.deleteByMember_mid(mid); // 테이블에서 리뷰 외래키 삭제 cascade 하면 멤버만 삭제해도 리뷰도 없어짐
    memberRepository.deleteById(mid);
  }

}
