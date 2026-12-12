package io.github.jeremybcook.client.garmin.model;


public class HeartRateZonesDTO {
    private String  trainingMethod;
    private Integer restingHeartRateUsed;
    private Integer lactateThresholdHeartRateUsed;
    private Integer zone1Floor;
    private Integer zone2Floor;
    private Integer zone3Floor;
    private Integer zone4Floor;
    private Integer zone5Floor;
    private Integer maxHeartRateUsed;
    private Boolean restingHrAutoUpdateUsed;
    private String  sport;

    public String  getTrainingMethod()                { return trainingMethod;                }
    public Integer getRestingHeartRateUsed()          { return restingHeartRateUsed;          }
    public Integer getLactateThresholdHeartRateUsed() { return lactateThresholdHeartRateUsed; }
    public Integer getZone1Floor()                    { return zone1Floor;                    }
    public Integer getZone2Floor()                    { return zone2Floor;                    }
    public Integer getZone3Floor()                    { return zone3Floor;                    }
    public Integer getZone4Floor()                    { return zone4Floor;                    }
    public Integer getZone5Floor()                    { return zone5Floor;                    }
    public Integer getMaxHeartRateUsed()              { return maxHeartRateUsed;              }
    public Boolean getRestingHrAutoUpdateUsed()       { return restingHrAutoUpdateUsed;       }
    public String  getSport()                         { return sport;                         }
}
