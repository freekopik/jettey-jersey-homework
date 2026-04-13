package com.example.jettyjerseyhomework.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class FilmSessionRequest {
    @NotBlank(message = "Название не может быть пустым")
    private String name;

    @NotBlank(message = "Жанр должен быть указан")
    private String genre;

    @NotNull(message = "Укажите количество мест")
    @Min(value = 1, message = "Мест должно быть не меньше 1")
    private Integer freePlaces;

    @NotNull(message = "Цена должна быть указана")
    @Min(value = 1, message = "Цена должна быть не меньше 1")
    private BigDecimal price;

    @NotNull(message = "Время начала не может быть пустым")
    private LocalDateTime startTime;
}