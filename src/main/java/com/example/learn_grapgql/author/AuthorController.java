package com.example.learn_grapgql.author;

import com.example.learn_grapgql.book.BookRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Slf4j
@Controller
@RequiredArgsConstructor
public class AuthorController {
  private final AuthorRepository authorRepository;
  private final BookRepository bookRepository;

  @QueryMapping
  public List<Author> authors(){
    return authorRepository.findAll();
  }

}
