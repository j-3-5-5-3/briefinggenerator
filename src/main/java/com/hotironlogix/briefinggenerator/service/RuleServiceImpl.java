package com.hotironlogix.briefinggenerator.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.hotironlogix.briefinggenerator.domain.Rule;
import com.hotironlogix.briefinggenerator.domain.Rulebook;
import com.hotironlogix.briefinggenerator.repository.RuleRepository;

@Service
public class RuleServiceImpl implements RuleService{

    private final RuleRepository ruleRepository;
    
    public RuleServiceImpl(RuleRepository ruleRepository) {
        this.ruleRepository = ruleRepository;
    }

    public Rule save(Rule rule) {
        return ruleRepository.save(rule);
    }

    public List<Rule> findByRulebook(Rulebook rulebook) {
        return ruleRepository.findByRulebook(rulebook);
    }
}
