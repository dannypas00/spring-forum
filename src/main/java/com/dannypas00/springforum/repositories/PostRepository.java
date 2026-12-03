package com.dannypas00.springforum.repositories;

import com.dannypas00.springforum.entities.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<Post, Long> {
}
