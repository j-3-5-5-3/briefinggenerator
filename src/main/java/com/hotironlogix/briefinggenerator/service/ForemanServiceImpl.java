package com.hotironlogix.briefinggenerator.service;

import java.util.Optional;
import org.springframework.stereotype.Service;
import com.hotironlogix.briefinggenerator.domain.Foreman;
import com.hotironlogix.briefinggenerator.exceptions.MissingForemanException;
import com.hotironlogix.briefinggenerator.repository.ForemanRepository;

@Service
public class ForemanServiceImpl implements ForemanService {

    private final ForemanRepository foremanRepository;
    
    public ForemanServiceImpl(ForemanRepository foremanRepository) {
        this.foremanRepository = foremanRepository;
    }

    @Override
    public Foreman findByBadgeNumber(String badgeNumber) {
        Optional<Foreman> result = foremanRepository.findByBadgeNumber(badgeNumber);
        if (result.isEmpty()) {
            throw new MissingForemanException("Foreman with badge number " + badgeNumber + " not found.");
        }
        else {
            return result.get();
        }
    }

}
