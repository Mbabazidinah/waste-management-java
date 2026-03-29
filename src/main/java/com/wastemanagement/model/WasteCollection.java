package com.wastemanagement.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "wastecollection")
public class WasteCollection {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Collection_ID")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "Bin_ID", nullable = false)
    private WasteBin bin;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TruckRoute_ID", nullable = false)
    private TruckRoute truckRoute;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "Center_ID", nullable = false)
    private RecyclingCenter center;

    @Column(name = "Collection_Date")
    private LocalDate collectionDate;

    @Column(name = "Weight")
    private BigDecimal weight;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public WasteBin getBin() { return bin; }
    public void setBin(WasteBin bin) { this.bin = bin; }
    public TruckRoute getTruckRoute() { return truckRoute; }
    public void setTruckRoute(TruckRoute truckRoute) { this.truckRoute = truckRoute; }
    public RecyclingCenter getCenter() { return center; }
    public void setCenter(RecyclingCenter center) { this.center = center; }
    public LocalDate getCollectionDate() { return collectionDate; }
    public void setCollectionDate(LocalDate collectionDate) { this.collectionDate = collectionDate; }
    public BigDecimal getWeight() { return weight; }
    public void setWeight(BigDecimal weight) { this.weight = weight; }
}
