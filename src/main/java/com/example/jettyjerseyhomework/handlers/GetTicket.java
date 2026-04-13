package com.example.jettyjerseyhomework.handlers;

import com.example.jettyjerseyhomework.repository.FilmSessionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequiredArgsConstructor
public class GetTicket {

    private final FilmSessionRepository repository;

    @PostMapping("/sessions/{id}/book")
    @Transactional
    public String handle(@PathVariable Long id) {
        try {
            var session = repository.findById(id)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Сеанс не найден"));

            if (session.getFreePlaces() <= 0) {
                return "Мест нет!";
            }

            session.setFreePlaces(session.getFreePlaces() - 1);
            repository.save(session);

            return "Билет забронирован!";
        } catch (org.springframework.orm.ObjectOptimisticLockingFailureException e) {
            return "Ой, кто-то оказался быстрее. Попробуйте еще раз!";
        }
    }
}