package com.pavlenko.DzJPA.repository;

import com.pavlenko.DzJPA.entity.RentalPoint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RentalPointRepository extends JpaRepository<RentalPoint, Long> {
}
