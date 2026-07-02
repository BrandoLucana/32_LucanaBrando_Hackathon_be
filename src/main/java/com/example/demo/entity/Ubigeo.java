package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "ubigeo")
public class Ubigeo {

    @Id
    @Column(name = "id_ubigeo", nullable = false, length = 6)
    private String idUbigeo;

    @Column(name = "department", nullable = false, length = 50)
    private String department;

    @Column(name = "province", nullable = false, length = 50)
    private String province;

    @Column(name = "district", nullable = false, length = 50)
    private String district;

    @Column(name = "zone", length = 200)
    private String zone;

    public String getIdUbigeo() {
        return idUbigeo;
    }

    public void setIdUbigeo(String idUbigeo) {
        this.idUbigeo = idUbigeo;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getZone() {
        return zone;
    }

    public void setZone(String zone) {
        this.zone = zone;
    }
}
