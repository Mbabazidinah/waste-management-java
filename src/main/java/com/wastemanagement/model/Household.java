package com.wastemanagement.model;

import jakarta.persistence.*;

@Entity
@Table(name = "household")
public class Household {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Household_ID")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "Cell_ID", nullable = false)
    private Cell cell;

    @Column(name = "Resident_Name", length = 100)
    private String residentName;

    @Column(name = "Contact", length = 50)
    private String contact;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Cell getCell() { return cell; }
    public void setCell(Cell cell) { this.cell = cell; }
    public String getResidentName() { return residentName; }
    public void setResidentName(String residentName) { this.residentName = residentName; }
    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }
}
