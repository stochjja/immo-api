package io.github.nicolasromeo.immo_api.controller;

import io.github.nicolasromeo.immo_api.dto.MutationDto;
import io.github.nicolasromeo.immo_api.dto.PageResponse;
import io.github.nicolasromeo.immo_api.repository.MutationRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/transactions")
public class MutationController {
    private final MutationRepository repository;

    public MutationController(MutationRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public PageResponse<MutationDto> list(@PageableDefault(size = 20) Pageable pageable) {
        return PageResponse.from(repository.findAll(pageable).map(MutationDto::from));
    }
}
