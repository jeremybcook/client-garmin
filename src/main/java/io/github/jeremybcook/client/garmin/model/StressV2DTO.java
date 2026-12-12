package io.github.jeremybcook.client.garmin.model;


public class StressV2DTO {
    private Integer avgLevel;
    private Integer maxLevel;
    private Double  restProportion;
    private Double  activityProportion;
    private Double  uncategorizedProportion;
    private Double  lowStressProportion;
    private Double  mediumStressProportion;
    private Double  highStressProportion;
    private String  qualifier;
    private Integer totalDurationInMillis;
    private Integer restDurationInMillis;
    private Integer activityDurationInMillis;
    private Integer uncategorizedDurationInMillis;
    private Integer lowStressDurationInMillis;
    private Integer mediumStressDurationInMillis;
    private Integer highStressDurationInMillis;

    public Integer getAvgLevel()                      { return avgLevel;                      }
    public Integer getMaxLevel()                      { return maxLevel;                      }
    public Double  getRestProportion()                { return restProportion;                }
    public Double  getActivityProportion()            { return activityProportion;            }
    public Double  getUncategorizedProportion()       { return uncategorizedProportion;       }
    public Double  getLowStressProportion()           { return lowStressProportion;           }
    public Double  getMediumStressProportion()        { return mediumStressProportion;        }
    public Double  getHighStressProportion()          { return highStressProportion;          }
    public String  getQualifier()                     { return qualifier;                     }
    public Integer getTotalDurationInMillis()         { return totalDurationInMillis;         }
    public Integer getRestDurationInMillis()          { return restDurationInMillis;          }
    public Integer getActivityDurationInMillis()      { return activityDurationInMillis;      }
    public Integer getUncategorizedDurationInMillis() { return uncategorizedDurationInMillis; }
    public Integer getLowStressDurationInMillis()     { return lowStressDurationInMillis;     }
    public Integer getMediumStressDurationInMillis()  { return mediumStressDurationInMillis;  }
    public Integer getHighStressDurationInMillis()    { return highStressDurationInMillis;    }
}
