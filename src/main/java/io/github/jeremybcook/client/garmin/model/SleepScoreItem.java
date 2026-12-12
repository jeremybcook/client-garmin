package io.github.jeremybcook.client.garmin.model;


public class SleepScoreItem {
    private Integer value;
    private String  qualifierKey;
    private Double  optimalStart;
    private Double  optimalEnd;
    private Double  idealStartInSeconds;
    private Double  idealEndInSeconds;

    public Integer getValue()               { return value;               }
    public String  getQualifierKey()        { return qualifierKey;        }
    public Double  getOptimalStart()        { return optimalStart;        }
    public Double  getOptimalEnd()          { return optimalEnd;          }
    public Double  getIdealStartInSeconds() { return idealStartInSeconds; }
    public Double  getIdealEndInSeconds()   { return idealEndInSeconds;   }
}
