package io.github.jeremybcook.client.garmin.model;


public class RespirationV2DTO {
    private Integer avgValue;
    private Integer maxValue;
    private Integer minValue;
    private Integer latestValue;
    private String  latestTimestampGmt;
    private Integer algorithmVersion;

    public Integer getAvgValue()           { return avgValue;           }
    public Integer getMaxValue()           { return maxValue;           }
    public Integer getMinValue()           { return minValue;           }
    public Integer getLatestValue()        { return latestValue;        }
    public String  getLatestTimestampGmt() { return latestTimestampGmt; }
    public Integer getAlgorithmVersion()   { return algorithmVersion;   }
}
