package com.example.jettyjerseyhomework.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class FilmSessionResponse {
    private Long id;
    private String name;
    private String genre;
    private Integer freePlaces;
    private BigDecimal price;
    private LocalDateTime startTime;
}