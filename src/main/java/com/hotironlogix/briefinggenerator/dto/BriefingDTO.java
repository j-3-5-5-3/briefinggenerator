package com.hotironlogix.briefinggenerator.dto;

import com.hotironlogix.briefinggenerator.domain.TrackProtection;

public class BriefingDTO {

    private String foremanName;

    private String workLocation;

    private String milepost;

    private TrackProtection trackProtection;

    private String workDescription;

    private Long safetyRule;

    private Long operatingRule;
    
    private boolean foulsTrack;

    public boolean getFoulsTrack() {
        return foulsTrack;
    }

    public void setFoulsTrack(boolean foulsTrack) {
        this.foulsTrack = foulsTrack;
    }

    public String getForemanName() {
        return foremanName;
    }

    public void setForemanName(String foremanName) {
        this.foremanName = foremanName;
    }

    public String getWorkLocation() {
        return workLocation;
    }

    public void setWorkLocation(String workLocation) {
        this.workLocation = workLocation;
    }

    public String getMilepost() {
        return milepost;
    }

    public void setMilepost(String milepost) {
        this.milepost = milepost;
    }

    public TrackProtection getTrackProtection() {
        return trackProtection;
    }

    public void setTrackProtection(TrackProtection trackProtection) {
        this.trackProtection = trackProtection;
    }

    public String getWorkDescription() {
        return workDescription;
    }

    public void setWorkDescription(String workDescription) {
        this.workDescription = workDescription;
    }

    public Long getSafetyRule() {
        return safetyRule;
    }

    public void setSafetyRule(Long safetyRule) {
        this.safetyRule = safetyRule;
    }

    public Long getOperatingRule() {
        return operatingRule;
    }

    public void setOperatingRule(Long operatingRule) {
        this.operatingRule = operatingRule;
    }  

}

