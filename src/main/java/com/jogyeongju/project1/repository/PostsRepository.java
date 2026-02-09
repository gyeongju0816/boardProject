package com.jogyeongju.project1.repository;

import com.jogyeongju.project1.domain.Posts;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostsRepository extends JpaRepository<Posts,Long> {
}
