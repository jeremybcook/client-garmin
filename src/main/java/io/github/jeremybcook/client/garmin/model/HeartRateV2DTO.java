package io.github.jeremybcook.client.garmin.model;


public class HeartRateV2DTO {
    private Integer minValue;
    private Integer maxValue;
    private Integer restingValue;
    private Integer alertCount;

    public Integer getMinValue()     { return minValue;     }
    public Integer getMaxValue()     { return maxValue;     }
    public Integer getRestingValue() { return restingValue; }
    public Integer getAlertCount()   { return alertCount;   }
}
