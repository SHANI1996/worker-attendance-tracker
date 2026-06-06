package com.sos.worker.controller;

import com.sos.worker.entity.Site;
import com.sos.worker.repository.SiteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sites")
@RequiredArgsConstructor
public class SiteController {

    private final SiteRepository siteRepo;
    
   
    @PostMapping
    public Site create(@RequestBody Site site) {
        return siteRepo.save(site);
    }

    @GetMapping("/{id}")
    public Site getById(@PathVariable Long id) {
        return siteRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("SITE_NOT_FOUND"));
    }

    @GetMapping
    public List<Site> getAll() {
        return siteRepo.findAll();
    }

    @PutMapping("/{id}")
    public Site update(@PathVariable Long id, @RequestBody Site req) {
        Site s = siteRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("SITE_NOT_FOUND"));

        s.setSiteName(req.getSiteName());
        s.setLocation(req.getLocation());
        s.setActive(req.isActive());

        return siteRepo.save(s);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        siteRepo.deleteById(id);
        return "DELETED";
    }
}