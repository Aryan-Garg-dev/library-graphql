package com.example.learn_grapgql.review;

public record ReviewFilter(
  Integer rating,
  Boolean verified,
  String reviewerName
){ }
