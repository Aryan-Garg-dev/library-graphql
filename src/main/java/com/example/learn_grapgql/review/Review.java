package com.example.learn_grapgql.review;

import com.example.learn_grapgql.book.Book;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class Review {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private Integer rating;  // 1-5 stars
  private String comment;
  @CreationTimestamp
  private LocalDateTime createdAt;
  private String reviewerName;
  private Boolean verified;  // verified purchase

  @ManyToOne(fetch = FetchType.LAZY)
  @ToString.Exclude
  private Book book;

  @Override
  public boolean equals(Object o) {
    if (o == null || getClass() != o.getClass()) return false;
    Review review = (Review) o;
    return Objects.equals(id, review.id);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, rating, comment, createdAt, reviewerName, verified, book);
  }
}
