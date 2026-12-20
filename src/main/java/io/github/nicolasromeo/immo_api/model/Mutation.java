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
    private String idMutation;
    private LocalDate dateMutation;
    private String idParcelle;
    private BigDecimal valeurFonciere;
    private String natureMutation;
    private Integer adresseNumero;
    private String adresseSuffixe;
    private String adresseNomVoie;
    private String codePostal;
    private String codeCommune;
    private String nomCommune;
    private String codeDepartement;
    private Double latitude;
    private Double longitude;
    private String typeLocal;
    private Integer surfaceReelleBati;
    private Integer nombrePiecesPrincipales;
    private Integer surfaceTerrain;
    private String natureCulture;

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

    public Integer getNombrePiecesPrincipales() {
        return nombrePiecesPrincipales;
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

    public void setSurfaceTerrain(Integer surfaceTerrain) {
        this.surfaceTerrain = surfaceTerrain;
    }

    public String getIdMutation() {
        return idMutation;
    }

    public void setIdMutation(String idMutation) {
        this.idMutation = idMutation;
    }

    public String getIdParcelle() {
        return idParcelle;
    }

    public void setIdParcelle(String idParcelle) {
        this.idParcelle = idParcelle;
    }

    public Integer getAdresseNumero() {
        return adresseNumero;
    }

    public void setAdresseNumero(Integer adresseNumero) {
        this.adresseNumero = adresseNumero;
    }

    public String getAdresseNomVoie() {
        return adresseNomVoie;
    }

    public void setAdresseNomVoie(String adresseNomVoie) {
        this.adresseNomVoie = adresseNomVoie;
    }

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    public void setNombrePiecesPrincipales(Integer nombrePiecesPrincipales) {
        this.nombrePiecesPrincipales = nombrePiecesPrincipales;
    }

    public String getNatureCulture() {
        return natureCulture;
    }

    public void setNatureCulture(String natureCulture) {
        this.natureCulture = natureCulture;
    }

    public String getAdresseSuffixe() {
        return adresseSuffixe;
    }

    public void setAdresseSuffixe(String adresseSuffixe) {
        this.adresseSuffixe = adresseSuffixe;
    }
}
