package com.example.jettyjerseyhomework.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;
import java.math.BigDecimal;

@Entity
@Table(name = "film_sessions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FilmSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Version
    private Long version;

    @Column(nullable = false)
    private String name;

    private String description;

    private String genre;

    @Column(name = "free_places", nullable = false)
    private Integer freePlaces;

    @Column(name = "price", precision = 19, scale = 2, nullable = false)
    private BigDecimal price;

    @Column(name = "start_time", nullable = false)
    private LocalDateTime startTime;
}