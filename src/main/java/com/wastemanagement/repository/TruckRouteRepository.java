package com.wastemanagement.repository;

import com.wastemanagement.model.TruckRoute;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TruckRouteRepository extends JpaRepository<TruckRoute, Long> {
}
