package com.example.learn_grapgql.search;

import com.example.learn_grapgql.author.AuthorRepository;
import com.example.learn_grapgql.book.BookRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Controller
@RequiredArgsConstructor
public class SearchController {
  private final BookRepository bookRepository;
  private final AuthorRepository authorRepository;

  @QueryMapping
  public List<Object> search(@Argument String text) {
    log.info("Searching for: {}", text);
    List<Object> results = new ArrayList<>();
    results.addAll(authorRepository.findAllByNameContainsIgnoreCase(text));
    results.addAll(bookRepository.findAllByTitleContainsIgnoreCase(text));
    return results;
  }
}
