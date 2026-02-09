package com.jogyeongju.project1.service;

import com.jogyeongju.project1.domain.Posts;
import com.jogyeongju.project1.repository.PostsRepository;
import com.jogyeongju.project1.web.dto.PostsResponseDto;
import com.jogyeongju.project1.web.dto.PostsSaveRequestDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
@Service
public class PostsService {
    private final PostsRepository postsRepository;

    @Transactional
    public Long save(PostsSaveRequestDto requestDto) {
        Posts posts = requestDto.toEntity();   // 1. Entity 생성
        return postsRepository.save(posts)     // 2. DB 저장
                .getId();                      // 3. 생성된 id 반환
    }

    @Transactional(readOnly = true)
    public List<PostsResponseDto> findAll() {
        return postsRepository.findAll().stream()
                .map(PostsResponseDto::new)
                .toList();
    }


}
