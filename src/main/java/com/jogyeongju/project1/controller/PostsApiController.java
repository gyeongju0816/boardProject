package com.jogyeongju.project1.controller;


import com.jogyeongju.project1.service.PostsService;
import com.jogyeongju.project1.web.dto.PostsResponseDto;
import com.jogyeongju.project1.web.dto.PostsSaveRequestDto;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequiredArgsConstructor
@RestController
public class PostsApiController {

    private final PostsService postsService;

    @PostMapping("/saveForm/post")
    public Long save(@RequestBody PostsSaveRequestDto requestDto){
        return postsService.save(requestDto);
    }

    @GetMapping("/posts")
    public List<PostsResponseDto> findAll() {
        return postsService.findAll();
    }

}
