package com.sos.worker.repository;

import com.sos.worker.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkerRepository extends JpaRepository<Worker, Long> {}