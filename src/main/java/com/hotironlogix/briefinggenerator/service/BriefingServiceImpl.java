package com.hotironlogix.briefinggenerator.service;

import java.time.Instant;

import org.springframework.stereotype.Service;

import com.hotironlogix.briefinggenerator.domain.JobBriefing;
import com.hotironlogix.briefinggenerator.domain.Rule;
import com.hotironlogix.briefinggenerator.domain.TrackProtection;
import com.hotironlogix.briefinggenerator.dto.BriefingDTO;
import com.hotironlogix.briefinggenerator.exceptions.MissingProtectionException;
import com.hotironlogix.briefinggenerator.repository.BriefingRepository;
import com.hotironlogix.briefinggenerator.repository.RuleRepository;

@Service
public class BriefingServiceImpl implements BriefingService {

    private final BriefingRepository briefingRepository;
    private final RuleRepository ruleRepository;
    private final ForemanService foremanService;

    public BriefingServiceImpl(BriefingRepository briefingRepository, RuleRepository ruleRepository,
                                ForemanService foremanService)
        {
        this.briefingRepository = briefingRepository;
        this.ruleRepository = ruleRepository;
        this.foremanService = foremanService;
    }

    private void checkTrackProtection(BriefingDTO briefingDTO) {
        TrackProtection protection = briefingDTO.getTrackProtection();

        if (briefingDTO.getFoulsTrack() && (protection == null || protection == TrackProtection.NONE)) {
            throw new MissingProtectionException("Work that fouls the track needs on-track protection.");
        }
    }

    @Override
    public JobBriefing save(BriefingDTO briefingDTO) {
        checkTrackProtection(briefingDTO);
        
        JobBriefing jobBriefing = new JobBriefing();
        jobBriefing.setForeman(foremanService.findByBadgeNumber(briefingDTO.getBadgeNumber()));
        jobBriefing.setWorkLocation(briefingDTO.getWorkLocation());
        jobBriefing.setMilepost(briefingDTO.getMilepost());
        jobBriefing.setTrackProtection(briefingDTO.getTrackProtection());
        jobBriefing.setWorkDescription(briefingDTO.getWorkDescription());
        Rule safetyRule = ruleRepository.findById(briefingDTO.getSafetyRule()).orElseThrow();
        Rule operatingRule = ruleRepository.findById(briefingDTO.getOperatingRule()).orElseThrow();
        jobBriefing.setSafetyRule(safetyRule);
        jobBriefing.setOperatingRule(operatingRule);
        jobBriefing.setHeldAt(Instant.now());
       
        return briefingRepository.save(jobBriefing);

    }

    @Override
    public JobBriefing findById(Long id) {
        return briefingRepository.findById(id).orElse(null);
    }

}
