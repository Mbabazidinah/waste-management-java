package com.wastemanagement.model;

import jakarta.persistence.*;

@Entity
@Table(name = "cell")
public class Cell {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Cell_ID")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "Sector_ID", nullable = false)
    private Sector sector;

    @Column(name = "C_NAME", length = 100)
    private String name;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Sector getSector() { return sector; }
    public void setSector(Sector sector) { this.sector = sector; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
