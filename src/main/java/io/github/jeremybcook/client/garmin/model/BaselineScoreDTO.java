package io.github.jeremybcook.client.garmin.model;


public class BaselineScoreDTO {
    private Integer lowUpper;
    private Integer balancedLow;
    private Integer balancedUpper;
    private Double  markerValue;

    public Integer getLowUpper()      { return lowUpper;      }
    public Integer getBalancedLow()   { return balancedLow;   }
    public Integer getBalancedUpper() { return balancedUpper; }
    public Double  getMarkerValue()   { return markerValue;   }
}
