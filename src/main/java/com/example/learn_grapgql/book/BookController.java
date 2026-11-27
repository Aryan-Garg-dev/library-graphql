package com.example.learn_grapgql.book;

import com.example.learn_grapgql.author.Author;
import com.example.learn_grapgql.author.AuthorRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.graphql.data.method.annotation.*;
import org.springframework.stereotype.Controller;

import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Controller
@RequiredArgsConstructor
public class BookController {
  private final BookRepository bookRepository;
  private final AuthorRepository authorRepository;

//  @SchemaMapping(typeName = "Query", field = "books")
//  @QueryMapping(name = "books")
  @QueryMapping
  public List<Book> books() {
    log.info("Fetching all books");
    return bookRepository.findAll();
  }

  @QueryMapping
  public Optional<Book> book(@Argument long id){
    return bookRepository.findById(id);
  }

  @SchemaMapping
  public Author author(Book book){
    return authorRepository.findById(book.getAuthor().getId()).orElse(null);
  }

  @MutationMapping
  public Book addBook(@Argument BookInput bookInput){
    Author author = authorRepository.findById(bookInput.authorId()).orElseThrow();
    return bookRepository.save(
      Book.builder()
        .title(bookInput.title())
        .author(author)
        .build()
    );
  }

//  @SchemaMapping
//  public List<Book> books(Author author) throws InterruptedException {
//    log.info("Getting books for {}", author);
//    Thread.sleep(1000);
//    return new ArrayList<>();
//  }

  @BatchMapping
  public List<List<Book>> books(List<Author> authors){
    log.info("Getting books for {}", authors);
    List<Long> authorIds = authors.stream().map(Author::getId).toList();
    List<Book> allBooks = bookRepository.findByAuthorIdIn(authorIds);
    Map<Long, List<Book>> booksByAuthorId = allBooks.stream()
      .collect(
        Collectors.groupingBy(book -> book.getAuthor().getId())
      );
    return authors.stream()
      .map(author -> booksByAuthorId.getOrDefault(author.getId(), Collections.emptyList()))
      .toList();
  }

}
