package org.bookshop.order.book;

import mockwebserver3.MockResponse;
import mockwebserver3.MockWebServer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.io.IOException;

public class BookClientTest {

  private MockWebServer mockWebServer;
  private BookClient bookClient;

  @BeforeEach
  void setup() throws IOException {
    this.mockWebServer = new MockWebServer();
    this.mockWebServer.start();

    var webClient = WebClient.builder()
        .baseUrl(mockWebServer.url("/").uri().toString())
        .build();

    this.bookClient = new BookClient(webClient);
  }

  @AfterEach
  void clean() throws IOException {
    this.mockWebServer.close();
  }

  @Test
  void whenBookExistsThenReturnBook() {
    var bookIsbn = "1234567890";

    var jsonResponse = """
        {
        "isbn": %s,
        "title": "Title",
        "author": "Author",
        "price": 9.90,
        "publisher": "Polarsophia"
        }
        """.formatted(bookIsbn);

    var mockResponse = new MockResponse.Builder()
        .addHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
        .body(jsonResponse)
        .build();

    mockWebServer.enqueue(mockResponse);

    Mono<Book> book = bookClient.getBookByIsbn(bookIsbn);

    StepVerifier.create(book)
        .expectNextMatches(b -> b.isbn().equals(bookIsbn))
        .verifyComplete();
  }
}
