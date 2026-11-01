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

    public void setId(long id) {
        this.id = id;
    }

    public void setDateMutation(LocalDate dateMutation) {
        this.dateMutation = dateMutation;
    }

    public void setNatureMutation(String natureMutation) {
        this.natureMutation = natureMutation;
    }

    public void setValeurFonciere(BigDecimal valeurFonciere) {
        this.valeurFonciere = valeurFonciere;
    }

    public void setCodePostal(String codePostal) {
        this.codePostal = codePostal;
    }

    public void setCodeCommune(String codeCommune) {
        this.codeCommune = codeCommune;
    }

    public void setNomCommune(String nomCommune) {
        this.nomCommune = nomCommune;
    }

    public void setCodeDepartement(String codeDepartement) {
        this.codeDepartement = codeDepartement;
    }

    public void setTypeLocal(String typeLocal) {
        this.typeLocal = typeLocal;
    }

    public void setSurfaceReelleBati(Integer surfaceReelleBati) {
        this.surfaceReelleBati = surfaceReelleBati;
    }

    public void setNombrePieces(Integer nombrePieces) {
        this.nombrePieces = nombrePieces;
    }

    public void setSurfaceTerrain(Integer surfaceTerrain) {
        this.surfaceTerrain = surfaceTerrain;
    }
}
