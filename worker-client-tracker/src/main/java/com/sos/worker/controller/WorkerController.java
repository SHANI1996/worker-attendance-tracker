package com.sos.worker.controller;

import com.sos.worker.entity.Worker;
import com.sos.worker.repository.WorkerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/workers")
@RequiredArgsConstructor
public class WorkerController {

    private final WorkerRepository workerRepo;

    
    @PostMapping
    public Worker create(@RequestBody Worker worker) {
        return workerRepo.save(worker);
    }

    @GetMapping("/{id}")
    public Worker getById(@PathVariable Long id) {
        return workerRepo.findById(id).orElseThrow(() -> new RuntimeException("WORKER_NOT_FOUND"));
    }

    @GetMapping
    public List<Worker> getAll() {
        return workerRepo.findAll();
    }

    @PutMapping("/{id}")
    public Worker update(@PathVariable Long id, @RequestBody Worker req) {
        Worker w = workerRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("WORKER_NOT_FOUND"));

        w.setName(req.getName());
        w.setPhone(req.getPhone());
        w.setDesignation(req.getDesignation());
        w.setDailyWageRate(req.getDailyWageRate());
        w.setActive(req.isActive());

        return workerRepo.save(w);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        workerRepo.deleteById(id);
        return "DELETED";
    }
}