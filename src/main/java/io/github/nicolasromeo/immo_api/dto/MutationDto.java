package io.github.nicolasromeo.immo_api.dto;

import io.github.nicolasromeo.immo_api.model.Mutation;

import java.math.BigDecimal;
import java.time.LocalDate;

public record MutationDto(Long id, LocalDate dateMutation, BigDecimal valeurFonciere, String nomCommune,
                          String typeLocal, Integer surfaceReelleBati) {
    public static MutationDto from(Mutation m) {
        return new MutationDto(m.getId(), m.getDateMutation(), m.getValeurFonciere(), m.getNomCommune(),
                m.getTypeLocal(), m.getSurfaceReelleBati());
    }
}
