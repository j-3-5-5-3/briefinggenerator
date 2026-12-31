package com.hotironlogix.briefinggenerator.service;

import com.hotironlogix.briefinggenerator.domain.Foreman;

public interface ForemanService {

    public Foreman findByBadgeNumber(String badgeNumber);

}
