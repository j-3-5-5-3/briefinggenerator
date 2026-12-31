package com.hotironlogix.briefinggenerator.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.hotironlogix.briefinggenerator.domain.JobBriefing;
import com.hotironlogix.briefinggenerator.domain.Rulebook;
import com.hotironlogix.briefinggenerator.dto.BriefingDTO;
import com.hotironlogix.briefinggenerator.exceptions.MissingForemanException;
import com.hotironlogix.briefinggenerator.exceptions.MissingProtectionException;
import com.hotironlogix.briefinggenerator.service.BriefingService;
import com.hotironlogix.briefinggenerator.service.RuleService;
import org.springframework.web.bind.annotation.PostMapping;


@RequestMapping("/briefing")
@Controller
public class BriefingController {

    private final BriefingService briefingService;
    private final RuleService ruleService;

    public BriefingController(BriefingService briefingService, RuleService ruleService) {
        this.briefingService = briefingService;
        this.ruleService = ruleService;
    }

    private void addRuleLists(Model model) {
        model.addAttribute("safetyRules", ruleService.findByRulebook(Rulebook.SAFETY));
        model.addAttribute("operatingRules", ruleService.findByRulebook(Rulebook.OPERATING));
    }


    @GetMapping("/new")
    public String newBriefing(Model model) {
        model.addAttribute("briefing", new BriefingDTO());
        addRuleLists(model);
        return "briefingform";
    }
    

    @PostMapping
    public String saveBriefing(@ModelAttribute("briefing") BriefingDTO briefingDTO, BindingResult result, Model model) {
        if (result.hasErrors()) {
            addRuleLists(model);
            return "briefingform";
        }
        try {
            JobBriefing saved = briefingService.save(briefingDTO);
            return "redirect:/briefing/" + saved.getId();
        } 
        catch (MissingProtectionException e) {
            result.rejectValue("trackProtection", "protection.required", e.getMessage());
            addRuleLists(model);
            return "briefingform";
        }
        catch (MissingForemanException e) {
            result.rejectValue("badgeNumber", "foreman.not.found", e.getMessage());
            addRuleLists(model);
            return "briefingform";
        }
    }

    @GetMapping("/{id}")
    public String showBriefing(@PathVariable Long id, Model model) {
        JobBriefing briefing = briefingService.findById(id);
        model.addAttribute("briefing", briefing);
        return "briefingview";
    }

}