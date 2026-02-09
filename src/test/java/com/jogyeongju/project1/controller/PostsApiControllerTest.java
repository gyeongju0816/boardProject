package com.jogyeongju.project1.controller;

import com.jogyeongju.project1.service.PostsService;
import com.jogyeongju.project1.web.dto.PostsSaveRequestDto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PostsApiController.class)
class PostsApiControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    PostsService postsService;   //  Service를 Mock

    @Test
    @DisplayName("POST /saveForm/post 는 저장된 id를 반환한다")
    void save_returns_id() throws Exception {

        // given
        when(postsService.save(ArgumentMatchers.any(PostsSaveRequestDto.class)))
                .thenReturn(1L);

        // when & then
        mockMvc.perform(post("/saveForm/post")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "title": "테스트 제목",
                                  "content": "테스트 내용",
                                  "author": "홍길동"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(content().string("1"));
    }
}
