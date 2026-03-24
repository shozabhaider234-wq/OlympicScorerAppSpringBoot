package com.OlympicsScorerApp.UniProject.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Sports {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int sportId;
    private String sportName;
    private String scoringMethod;
    private String sportType;

    public String getScoringMethod() {
        return scoringMethod;
    }

    public void setScoringMethod(String scoringMethod) {
        this.scoringMethod = scoringMethod;
    }

    public String getSportName() {
        return sportName;
    }

    public void setSportName(String sportName) {
        this.sportName = sportName;
    }

    public int getSportsID() {
        return sportId;
    }

    public void setSportsID(int sportId) {
        this.sportId = sportId;
    }

    public String getSportType() {
        return sportType;
    }

    public void setSportType(String sportType) {
        this.sportType = sportType;
    }
}
