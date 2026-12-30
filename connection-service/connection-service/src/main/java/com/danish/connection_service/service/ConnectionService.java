package com.danish.connection_service.service;

import com.danish.connection_service.entity.Person;
import com.danish.connection_service.repository.PersonRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
@Slf4j
public class ConnectionService {

    private final PersonRepository personRepository;

    public List<Person> getFirstDegreeConnections(Long userId) {
        log.info("Getting first degree connections for userId={}", userId);
        return personRepository.getFirstDegreeConnections(userId);
    }
}
