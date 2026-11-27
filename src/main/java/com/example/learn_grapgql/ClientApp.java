package com.example.learn_grapgql;

import com.example.learn_grapgql.book.Book;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.restclient.autoconfigure.RestClientAutoConfiguration;
import org.springframework.context.annotation.Import;
import org.springframework.graphql.client.HttpSyncGraphQlClient;
import org.springframework.web.client.RestClient;

@Slf4j
@Import(RestClientAutoConfiguration.class)
public class ClientApp implements ApplicationRunner {
  private final HttpSyncGraphQlClient client;
  public ClientApp(RestClient.Builder builder){
    RestClient restClient = builder
      .baseUrl("http://localhost:8080/graphql")
      .build();

    this.client = HttpSyncGraphQlClient.builder(restClient).build();
  }

  static void main(String[] args) {
    new SpringApplicationBuilder(ClientApp.class)
      .web(WebApplicationType.NONE)
      .run(args);
  }

  @Override
  public void run(ApplicationArguments args) throws Exception {
    log.info("ClientApp started");

    var document = """
      query findBookById($id: ID!){
        book(id: $id) {
          id
          title
          author {
            id
            name
          }
        }
      }
      """;

    Book book = client.document(document)
      .variable("id", 1L)
      .retrieveSync("book")
      .toEntity(Book.class);

    if (book != null) {
      System.out.println("Book retrieved: " + book.getTitle());
    }
  }
}
