package com.wastemanagement.repository;

import com.wastemanagement.model.WasteBin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WasteBinRepository extends JpaRepository<WasteBin, Long> {
}
