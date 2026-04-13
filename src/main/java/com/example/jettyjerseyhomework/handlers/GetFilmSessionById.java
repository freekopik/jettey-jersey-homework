package com.example.jettyjerseyhomework.handlers;

import com.example.jettyjerseyhomework.dto.FilmSessionResponse;
import com.example.jettyjerseyhomework.mapper.FilmSessionMapper;
import com.example.jettyjerseyhomework.repository.FilmSessionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequiredArgsConstructor
public class GetFilmSessionById {
    private final FilmSessionRepository repository;
    private final FilmSessionMapper mapper;

    @GetMapping("/sessions/{id}")
    public FilmSessionResponse handle(@PathVariable Long id) {
        return repository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Сеанс не найден"));
    }
}