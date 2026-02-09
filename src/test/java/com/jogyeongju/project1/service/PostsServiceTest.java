package com.jogyeongju.project1.service;

import com.jogyeongju.project1.domain.Posts;
import com.jogyeongju.project1.repository.PostsRepository;
import com.jogyeongju.project1.web.dto.PostsSaveRequestDto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PostsServiceTest {

    @Mock
    private PostsRepository postsRepository;

    @InjectMocks
    private PostsService postsService;

    @Test
    @DisplayName("게시글 저장 시 저장된 엔티티의 id를 반환한다")
    void boardServiceTest() {
        // given
        PostsSaveRequestDto dto = PostsSaveRequestDto.builder()
                .title("테스트 제목")
                .content("테스트 내용")
                .author("홍길동")
                .build();

        // Repository.save() 결과로 'id가 있는 Posts'를 반환하도록 세팅
        Posts saved = Posts.builder()
                .title(dto.getTitle())
                .content(dto.getContent())
                .author(dto.getAuthor())
                .build();

        // id는 @GeneratedValue라 원래 DB가 넣지만, 단위테스트에서는 우리가 가짜로 세팅해야 함
        // ReflectionTestUtils로 id를 주입(아래)
        org.springframework.test.util.ReflectionTestUtils.setField(saved, "id", 1L);

        when(postsRepository.save(any(Posts.class))).thenReturn(saved);

        // when
        Long result = postsService.save(dto);

        // then
        assertThat(result).isEqualTo(1L);
    }
}
