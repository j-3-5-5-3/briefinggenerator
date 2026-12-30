package com.hotironlogix.briefinggenerator.service;

import java.util.List;

import com.hotironlogix.briefinggenerator.domain.Rule;
import com.hotironlogix.briefinggenerator.domain.Rulebook;

public interface RuleService {
    
    public Rule save(Rule rule);

    public List<Rule> findByRulebook(Rulebook rulebook);
    

}
