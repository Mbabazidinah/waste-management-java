package com.wastemanagement.repository;

import com.wastemanagement.model.WasteCollection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WasteCollectionRepository extends JpaRepository<WasteCollection, Long> {
}
