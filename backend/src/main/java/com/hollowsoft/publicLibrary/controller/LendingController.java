package com.hollowsoft.publicLibrary.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hollowsoft.publicLibrary.model.Lending;
import com.hollowsoft.publicLibrary.repository.LendingRepository;

@RestController
@RequestMapping("/api/lendings")
public class LendingController {

    private final LendingRepository lendingRepository;

    public LendingController(LendingRepository lendingRepository) {
        this.lendingRepository = lendingRepository;
    }

    @GetMapping
    public List<Lending> findAll() {
        return lendingRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Lending> findById(@PathVariable String id) {
        Optional<Lending> opt = lendingRepository.findById(id);
        return opt.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public Lending create(@RequestBody Lending lending) {
        return lendingRepository.save(lending);
    }
}