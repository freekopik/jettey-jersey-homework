package com.example.jettyjerseyhomework.repository;

import com.example.jettyjerseyhomework.entity.FilmSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface FilmSessionRepository extends JpaRepository<FilmSession, Long> {
    List<FilmSession> findByGenre(String genre);
}
