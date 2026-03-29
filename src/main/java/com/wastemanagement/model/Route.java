package com.wastemanagement.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "route")
public class Route {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Route_ID")
    private Long id;

    @Column(name = "Start_Point", length = 100)
    private String startPoint;

    @Column(name = "End_Point", length = 100)
    private String endPoint;

    @Column(name = "Schedule")
    private LocalDate schedule;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getStartPoint() { return startPoint; }
    public void setStartPoint(String startPoint) { this.startPoint = startPoint; }
    public String getEndPoint() { return endPoint; }
    public void setEndPoint(String endPoint) { this.endPoint = endPoint; }
    public LocalDate getSchedule() { return schedule; }
    public void setSchedule(LocalDate schedule) { this.schedule = schedule; }
}
