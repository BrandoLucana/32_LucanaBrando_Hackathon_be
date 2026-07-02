package com.example.demo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "promoter")
public class Promoter extends Auditable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_promoter")
    private Integer idPromoter;

    @NotBlank
    @Size(max = 50)
    @Column(name = "first_name", nullable = false, length = 50)
    private String firstName;

    @NotBlank
    @Size(max = 50)
    @Column(name = "last_name", nullable = false, length = 50)
    private String lastName;

    @NotBlank
    @Size(max = 10)
    @Column(name = "document_type", nullable = false, length = 10)
    private String documentType;

    @NotBlank
    @Size(max = 20)
    @Column(name = "numer_doc", nullable = false, unique = true, length = 20)
    private String numerDoc;

    @NotBlank
    @Email
    @Size(max = 100)
    @Column(name = "corporate_email", nullable = false, unique = true, length = 100)
    private String corporateEmail;

    @Size(max = 15)
    @Column(name = "phone", length = 15)
    private String phone;

    @Size(max = 200)
    @Column(name = "adress", length = 200)
    private String adress;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_locations", nullable = false)
    private Locations locations;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_ubigeo", nullable = false)
    private Ubigeo ubigeo;

    public Integer getIdPromoter() {
        return idPromoter;
    }

    public void setIdPromoter(Integer idPromoter) {
        this.idPromoter = idPromoter;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getDocumentType() {
        return documentType;
    }

    public void setDocumentType(String documentType) {
        this.documentType = documentType;
    }

    public String getNumerDoc() {
        return numerDoc;
    }

    public void setNumerDoc(String numerDoc) {
        this.numerDoc = numerDoc;
    }

    public String getCorporateEmail() {
        return corporateEmail;
    }

    public void setCorporateEmail(String corporateEmail) {
        this.corporateEmail = corporateEmail;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAdress() {
        return adress;
    }

    public void setAdress(String adress) {
        this.adress = adress;
    }

    public Locations getLocations() {
        return locations;
    }

    public void setLocations(Locations locations) {
        this.locations = locations;
    }

    public Ubigeo getUbigeo() {
        return ubigeo;
    }

    public void setUbigeo(Ubigeo ubigeo) {
        this.ubigeo = ubigeo;
    }
}
