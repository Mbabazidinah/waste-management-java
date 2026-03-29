package com.wastemanagement.model;

import jakarta.persistence.*;

@Entity
@Table(name = "truckroute", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"Truck_ID", "Route_ID"})
})
public class TruckRoute {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "TruckRoute_ID")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "Truck_ID", nullable = false)
    private CollectionTruck truck;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "Route_ID", nullable = false)
    private Route route;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public CollectionTruck getTruck() { return truck; }
    public void setTruck(CollectionTruck truck) { this.truck = truck; }
    public Route getRoute() { return route; }
    public void setRoute(Route route) { this.route = route; }
}
