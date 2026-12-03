package com.dannypas00.springforum.repositories;

import com.dannypas00.springforum.entities.Post;
import org.springframework.data.repository.ListPagingAndSortingRepository;

import java.util.Optional;

public interface PostRepository extends ListPagingAndSortingRepository<Post, Long> {

}
