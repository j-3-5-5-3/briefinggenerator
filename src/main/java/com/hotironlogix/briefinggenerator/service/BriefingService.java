package com.hotironlogix.briefinggenerator.service;

import com.hotironlogix.briefinggenerator.domain.JobBriefing;
import com.hotironlogix.briefinggenerator.dto.BriefingDTO;

public interface BriefingService {
    
    public JobBriefing save(BriefingDTO briefingDTO);
    public JobBriefing findById(Long id);
}
