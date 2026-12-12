package io.github.jeremybcook.client.garmin.model;


public class SummaryTypeDataDTO {
    private String summaryType;
    private Double minValue;
    private Double maxValue;
    private Double avgValue;

    public String getSummaryType() { return summaryType; }
    public Double getMinValue()    { return minValue;    }
    public Double getMaxValue()    { return maxValue;    }
    public Double getAvgValue()    { return avgValue;    }
}
