package com.example.bookhub.dto;
import java.math.BigDecimal;
public record BookResponse(Long id, String title, String author, BigDecimal price) {}
