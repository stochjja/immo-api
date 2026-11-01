package io.github.nicolasromeo.immo_api.controller;

import io.github.nicolasromeo.immo_api.fixture.MutationFixture;
import io.github.nicolasromeo.immo_api.model.Mutation;
import io.github.nicolasromeo.immo_api.repository.MutationRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest
class MutationControllerTest {
    @Autowired
    MockMvc mockMvc;
    @MockitoBean
    MutationRepository repository;

    @Test
    void listeLesTransactionsPaginees() throws Exception {
        Mutation m = MutationFixture.createSimpleMutation("Limoges", "185000", 62);
        Page<Mutation> page = new PageImpl<>(List.of(m), PageRequest.of(0, 20), 1);
        given(repository.findAll(any(Pageable.class))).willReturn(page);

        mockMvc.perform(get("/transactions").param("page", "0").param("size", "20"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].nomCommune").value("Limoges"))
                .andExpect(jsonPath("$.totalElements").value(1));
    }

    @ParameterizedTest
    @ValueSource(strings = {"-1", "0", "101", "abc"})
    void tailleInvalideRenvoie400(String size) throws Exception {
        mockMvc.perform(get("/transactions").param("size", size))
                .andExpect(status().isBadRequest());
    }

    @Test
    void pageNegativeRenvoie400() throws Exception {
        mockMvc.perform(get("/transactions").param("page", "-1"))
                .andExpect(status().isBadRequest());
    }
}