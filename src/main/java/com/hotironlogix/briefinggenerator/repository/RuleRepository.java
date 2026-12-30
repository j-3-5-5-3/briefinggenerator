package com.hotironlogix.briefinggenerator.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hotironlogix.briefinggenerator.domain.Rule;
import com.hotironlogix.briefinggenerator.domain.Rulebook;

public interface RuleRepository extends JpaRepository<Rule, Long> {

    List<Rule> findByRulebook(Rulebook rulebook);
    
    
}
