package com.appsweb.tarea4.product.repository;

import com.appsweb.tarea4.product.Log;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LogRepository extends JpaRepository<Log, Long> {
}
