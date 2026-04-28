package com.example.sirenalertla.service;


import com.example.sirenalertla.entity.Siren;
import com.example.sirenalertla.repository.SirenRepository;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SirenService {

    private final SirenRepository sirenRepository;

    public SirenService(SirenRepository sirenRepository) {
        this.sirenRepository = sirenRepository;
    }

    public List<Siren> getAllSiren() {
        return sirenRepository.findAll();
    }

}
