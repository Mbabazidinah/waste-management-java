package com.wastemanagement.repository;

import com.wastemanagement.model.CollectionTruck;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CollectionTruckRepository extends JpaRepository<CollectionTruck, Long> {
}
