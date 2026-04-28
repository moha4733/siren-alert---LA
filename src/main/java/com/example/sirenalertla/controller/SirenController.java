package com.example.sirenalertla.controller;

import com.example.sirenalertla.entity.Siren;
import com.example.sirenalertla.service.SirenService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/sirens")
public class SirenController {

    private final SirenService sirenService;

    public SirenController(SirenService  sirenService) {
        this.sirenService = sirenService;

    }
    @GetMapping
    public ResponseEntity<List<Siren>> findAll(){
        return ResponseEntity.ok(sirenService.getAllSiren());
    }

}
