package com.hotironlogix.briefinggenerator.bootstrap;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.hotironlogix.briefinggenerator.domain.Rule;
import com.hotironlogix.briefinggenerator.domain.Rulebook;
import com.hotironlogix.briefinggenerator.repository.RuleRepository;

@Component
public class Bootstrap implements CommandLineRunner {

    private final RuleRepository ruleRepository;

    public Bootstrap(RuleRepository ruleRepository) {
        this.ruleRepository = ruleRepository;
    }

    @Override
    public void run(String... args) {
        if (ruleRepository.count() > 0) {
            return;
        }

        Rule safetyRule = new Rule();
        safetyRule.setRuleNumber("SR-001");
        safetyRule.setTitle("Safety Rule 1");
        safetyRule.setText("This is the text for Safety Rule 1.");
        safetyRule.setRulebook(Rulebook.SAFETY);
        ruleRepository.save(safetyRule);

        Rule operatingRule = new Rule();
        operatingRule.setRuleNumber("OR-001");
        operatingRule.setTitle("Operating Rule 1");
        operatingRule.setText("This is the text for Operating Rule 1.");
        operatingRule.setRulebook(Rulebook.OPERATING);
        ruleRepository.save(operatingRule);
    }
}