package com.wastemanagement.model;

import jakarta.persistence.*;

@Entity
@Table(name = "sector")
public class Sector {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Sector_ID")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "District_ID", nullable = false)
    private District district;

    @Column(name = "S_NAME", nullable = false, length = 100)
    private String name;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public District getDistrict() { return district; }
    public void setDistrict(District district) { this.district = district; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
