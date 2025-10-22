package com.pavlenko.DzJPA.repository;

import com.pavlenko.DzJPA.entity.MediaRental;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MediaRentalRepository extends JpaRepository<MediaRental, Long> {
    List<MediaRental> findByClosedFalse();
    List<MediaRental> findByMediaIdAndClosedFalse(Long mediaId);
    List<MediaRental> findByClientId(Long clientId);
    List<MediaRental> findByMediaId(Long mediaId);
}
