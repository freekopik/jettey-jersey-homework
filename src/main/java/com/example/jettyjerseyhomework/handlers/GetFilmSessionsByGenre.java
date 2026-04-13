package com.example.jettyjerseyhomework.handlers;

import com.example.jettyjerseyhomework.dto.FilmSessionResponse;
import com.example.jettyjerseyhomework.mapper.FilmSessionMapper;
import com.example.jettyjerseyhomework.repository.FilmSessionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class GetFilmSessionsByGenre {

    private final FilmSessionRepository repository;
    private final FilmSessionMapper mapper;

    @GetMapping("/sessions/search")
    public List<FilmSessionResponse> handle(@RequestParam String genre) {
        return repository.findByGenre(genre).stream()
                .map(mapper::toResponse)
                .toList();
    }
}