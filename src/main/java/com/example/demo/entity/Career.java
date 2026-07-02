package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "career", uniqueConstraints = {
        @UniqueConstraint(name = "uq_career_name", columnNames = "name")
})
public class Career {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_career")
    private Integer idCareer;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "cycle_duration", nullable = false)
    private Integer cycleDuration;

    @Column(name = "description", length = 200)
    private String description;

    public Integer getIdCareer() {
        return idCareer;
    }

    public void setIdCareer(Integer idCareer) {
        this.idCareer = idCareer;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getCycleDuration() {
        return cycleDuration;
    }

    public void setCycleDuration(Integer cycleDuration) {
        this.cycleDuration = cycleDuration;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
