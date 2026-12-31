package com.hotironlogix.briefinggenerator.domain;

import java.time.Instant;
import java.time.format.DateTimeFormatter;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class JobBriefing {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    @Column(name = "id", nullable = false, updatable = false)
    private Long id;
    
    private String briefingNumber;

    @ManyToOne
    @JoinColumn(name = "foreman_id")
    private Foreman foreman;

    @Column(name = "held_at", nullable = false)
    private Instant heldAt;

    @Column(name = "work_location", nullable = false)
    private String workLocation;

    @Column(name = "milepost", nullable = false)
    private String milepost;

    @Enumerated(EnumType.STRING)
    @Column(name = "track_protection", nullable = false)
    private TrackProtection trackProtection;

    @Column(name = "work_description", columnDefinition = "TEXT", nullable = false)
    private String workDescription;

    @ManyToOne
    @JoinColumn(name = "safety_rule_id", nullable = false)
    private Rule safetyRule;

    @ManyToOne
    @JoinColumn(name = "operating_rule_id", nullable = false)
    private Rule operatingRule;  

    @Column(name = "fouls_track")
    private boolean foulsTrack;

    // Getters and Setters for all fields of entity JobBriefing.
    public boolean getFoulsTrack() {
        return foulsTrack;
    }

    public void setFoulsTrack(boolean foulsTrack) {
        this.foulsTrack = foulsTrack;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBriefingNumber() {
        String when = DateTimeFormatter.ofPattern("yyyyMMdd").withZone(java.time.ZoneId.systemDefault()).format(heldAt);
        String mp = milepost.toUpperCase().replace(" ", "");
        
        return when + "-" + mp + "-" + id;
    }

    public void setBriefingNumber(String briefingNumber) {
        this.briefingNumber = briefingNumber;
    }

    public Foreman getForeman() {
        return foreman;
    }

    public void setForeman(Foreman foreman) {
        this.foreman = foreman;
    }


    public Instant getHeldAt() {
        return heldAt;
    }

    public void setHeldAt(Instant heldAt) {
        this.heldAt = heldAt;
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

    public TrackProtection getTrackProtection() {
        return trackProtection;
    }
    public void setTrackProtection(TrackProtection trackProtection) {
        this.trackProtection = trackProtection;
    }

    public void setMilepost(String milepost) {
        this.milepost = milepost;
    }

    public String getWorkDescription() {
        return workDescription;
    }

    public void setWorkDescription(String workDescription) {
        this.workDescription = workDescription;
    }

    public Rule getSafetyRule() {
        return safetyRule;
    }

    public void setSafetyRule(Rule safetyRule) {
        this.safetyRule = safetyRule;
    }

    public Rule getOperatingRule() {
        return operatingRule;
    }

    public void setOperatingRule(Rule operatingRule) {
        this.operatingRule = operatingRule;
    }

    // equals() and hashCode()

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((id == null) ? 0 : id.hashCode());
        result = prime * result + ((briefingNumber == null) ? 0 : briefingNumber.hashCode());
        result = prime * result + ((foreman == null) ? 0 : foreman.hashCode());
        result = prime * result + ((heldAt == null) ? 0 : heldAt.hashCode());
        result = prime * result + ((workLocation == null) ? 0 : workLocation.hashCode());
        result = prime * result + ((milepost == null) ? 0 : milepost.hashCode());
        result = prime * result + ((trackProtection == null) ? 0 : trackProtection.hashCode());
        result = prime * result + ((workDescription == null) ? 0 : workDescription.hashCode());
        result = prime * result + ((safetyRule == null) ? 0 : safetyRule.hashCode());
        result = prime * result + ((operatingRule == null) ? 0 : operatingRule.hashCode());
        result = prime * result + (foulsTrack ? 1231 : 1237);
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        JobBriefing other = (JobBriefing) obj;
        if (id == null) {
            if (other.id != null)
                return false;
        } else if (!id.equals(other.id))
            return false;
        if (briefingNumber == null) {
            if (other.briefingNumber != null)
                return false;
        } else if (!briefingNumber.equals(other.briefingNumber))
            return false;
        if (foreman == null) {
            if (other.foreman != null)
                return false;
        } else if (!foreman.equals(other.foreman))
            return false;
        if (heldAt == null) {
            if (other.heldAt != null)
                return false;
        } else if (!heldAt.equals(other.heldAt))
            return false;
        if (workLocation == null) {
            if (other.workLocation != null)
                return false;
        } else if (!workLocation.equals(other.workLocation))
            return false;
        if (milepost == null) {
            if (other.milepost != null)
                return false;
        } else if (!milepost.equals(other.milepost))
            return false;
        if (trackProtection != other.trackProtection)
            return false;
        if (workDescription == null) {
            if (other.workDescription != null)
                return false;
        } else if (!workDescription.equals(other.workDescription))
            return false;
        if (safetyRule == null) {
            if (other.safetyRule != null)
                return false;
        } else if (!safetyRule.equals(other.safetyRule))
            return false;
        if (operatingRule == null) {
            if (other.operatingRule != null)
                return false;
        } else if (!operatingRule.equals(other.operatingRule))
            return false;
        if (foulsTrack != other.foulsTrack)
            return false;
        return true;
    }


    
}
