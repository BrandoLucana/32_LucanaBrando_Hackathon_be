package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "locations")
public class Locations {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_locations")
    private Integer idLocations;

    @Column(name = "name_locations", nullable = false, length = 100)
    private String nameLocations;

    @Column(name = "city", nullable = false, length = 50)
    private String city;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_ubigeo", nullable = false)
    private Ubigeo ubigeo;

    public Integer getIdLocations() {
        return idLocations;
    }

    public void setIdLocations(Integer idLocations) {
        this.idLocations = idLocations;
    }

    public String getNameLocations() {
        return nameLocations;
    }

    public void setNameLocations(String nameLocations) {
        this.nameLocations = nameLocations;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public Ubigeo getUbigeo() {
        return ubigeo;
    }

    public void setUbigeo(Ubigeo ubigeo) {
        this.ubigeo = ubigeo;
    }
}
