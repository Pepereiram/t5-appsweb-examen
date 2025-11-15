package com.appsweb.tarea4.services;

import com.appsweb.tarea4.product.Log;
import com.appsweb.tarea4.product.repository.LogRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LogService {

    @Autowired
    private final LogRepository logRepository;

    @Autowired
    public LogService(LogRepository logRepository) {
        this.logRepository = logRepository;
    }

    public List<Log> findAll() {
        return logRepository.findAll();
    }

    public Optional<Log> findById(Long id) {
        return logRepository.findById(id);
    }

    public Log saveLog(Log log) {
        return logRepository.save(log);
    }

}
