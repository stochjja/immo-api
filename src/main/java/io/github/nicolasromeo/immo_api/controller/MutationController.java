package io.github.nicolasromeo.immo_api.controller;

import io.github.nicolasromeo.immo_api.dto.MutationDto;
import io.github.nicolasromeo.immo_api.dto.PageResponse;
import io.github.nicolasromeo.immo_api.repository.MutationRepository;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/transactions")
public class MutationController {
    private final MutationRepository repository;

    public MutationController(MutationRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public PageResponse<MutationDto> list(
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "20") @Min(1) @Max(100) int size
    ) {
        final Pageable pageable = PageRequest.of(page, size);
        return PageResponse.from(repository.findAll(pageable).map(MutationDto::from));
    }
}
