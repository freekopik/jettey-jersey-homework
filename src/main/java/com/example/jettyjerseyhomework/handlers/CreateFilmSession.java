package com.example.jettyjerseyhomework.handlers;

import com.example.jettyjerseyhomework.dto.FilmSessionRequest;
import com.example.jettyjerseyhomework.dto.FilmSessionResponse;
import com.example.jettyjerseyhomework.entity.FilmSession;
import com.example.jettyjerseyhomework.mapper.FilmSessionMapper;
import com.example.jettyjerseyhomework.repository.FilmSessionRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class CreateFilmSession {

    private final FilmSessionRepository repository;
    private final FilmSessionMapper mapper;

    @PostMapping("/sessions")
    public FilmSessionResponse handle(@Valid @RequestBody FilmSessionRequest request) {
        FilmSession entity = mapper.toEntity(request);
        FilmSession saved = repository.save(entity);
        return mapper.toResponse(saved);
    }
}