package com.example.jettyjerseyhomework.mapper;

import com.example.jettyjerseyhomework.dto.FilmSessionRequest;
import com.example.jettyjerseyhomework.dto.FilmSessionResponse;
import com.example.jettyjerseyhomework.entity.FilmSession;
import org.springframework.stereotype.Component;

@Component
public class FilmSessionMapper {

    public FilmSession toEntity(FilmSessionRequest request) {
        FilmSession entity = new FilmSession();
        entity.setName(request.getName());
        entity.setGenre(request.getGenre());
        entity.setPrice(request.getPrice());
        entity.setFreePlaces(request.getFreePlaces());
        entity.setStartTime(request.getStartTime());
        return entity;
    }

    public FilmSessionResponse toResponse(FilmSession entity) {
        FilmSessionResponse response = new FilmSessionResponse();
        response.setId(entity.getId());
        response.setName(entity.getName());
        response.setGenre(entity.getGenre());
        response.setPrice(entity.getPrice());
        response.setFreePlaces(entity.getFreePlaces());
        response.setStartTime(entity.getStartTime());
        return response;
    }
}