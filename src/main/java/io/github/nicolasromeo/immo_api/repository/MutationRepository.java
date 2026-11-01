package io.github.nicolasromeo.immo_api.repository;

import io.github.nicolasromeo.immo_api.model.Mutation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MutationRepository extends JpaRepository<Mutation, Long> {
}