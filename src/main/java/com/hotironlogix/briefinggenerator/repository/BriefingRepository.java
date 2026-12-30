package com.hotironlogix.briefinggenerator.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hotironlogix.briefinggenerator.domain.JobBriefing;


public interface BriefingRepository extends JpaRepository<JobBriefing, Long> {

}
