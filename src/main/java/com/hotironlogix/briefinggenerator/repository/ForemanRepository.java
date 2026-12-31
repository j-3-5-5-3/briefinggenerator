package com.hotironlogix.briefinggenerator.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hotironlogix.briefinggenerator.domain.Foreman;

public interface ForemanRepository extends JpaRepository<Foreman, Long> {

    Optional<Foreman> findByBadgeNumber(String badgeNumber);
    
}
