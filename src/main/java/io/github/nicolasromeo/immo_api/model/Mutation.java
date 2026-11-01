package io.github.nicolasromeo.immo_api.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "mutation")
public class Mutation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private LocalDate dateMutation;
    private String natureMutation;
    private BigDecimal valeurFonciere;
    private String codePostal;
    private String codeCommune;
    private String nomCommune;
    private String codeDepartement;
    private String typeLocal;
    private Integer surfaceReelleBati;
    private Integer nombrePieces;
    private Integer surfaceTerrain;

    public Mutation() {
    }

    public long getId() {
        return id;
    }

    public LocalDate getDateMutation() {
        return dateMutation;
    }

    public String getNatureMutation() {
        return natureMutation;
    }

    public BigDecimal getValeurFonciere() {
        return valeurFonciere;
    }

    public String getCodePostal() {
        return codePostal;
    }

    public String getCodeCommune() {
        return codeCommune;
    }

    public String getNomCommune() {
        return nomCommune;
    }

    public String getCodeDepartement() {
        return codeDepartement;
    }

    public String getTypeLocal() {
        return typeLocal;
    }

    public Integer getSurfaceReelleBati() {
        return surfaceReelleBati;
    }

    public Integer getNombrePieces() {
        return nombrePieces;
    }

    public Integer getSurfaceTerrain() {
        return surfaceTerrain;
    }
}
