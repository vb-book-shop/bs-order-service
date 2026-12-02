package org.bookshop.order.domain;

import org.bookshop.order.book.Book;
import org.bookshop.order.book.BookClient;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class OrderService {

  private final OrderRepository orderRepo;
  private final BookClient bookClient;

  public static Order buildRejectedOrder(String bookIsbn, int quantity) {
    return Order.of(bookIsbn, null, null, quantity, OrderStatus.REJECTED);
  }

  public static Order buildAcceptedOrder(Book book, int quantity) {
    return Order.of(
        book.isbn(),
        book.title() + " - " + book.author(),
        book.price(),
        quantity,
        OrderStatus.ACCEPTED
    );
  }

  public OrderService(final OrderRepository orderRepo, final BookClient bookClient) {
    this.orderRepo = orderRepo;
    this.bookClient = bookClient;
  }

  public Flux<Order> getAllOrders() {
    return orderRepo.findAll();
  }

  public Mono<Order> submitOrder(String isbn, int quantity) {
    return bookClient.getBookByIsbn(isbn)
        .map(book -> buildAcceptedOrder(book, quantity))
        .defaultIfEmpty(buildRejectedOrder(isbn, quantity))
        .flatMap(orderRepo::save);
  }
}
