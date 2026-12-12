package io.github.jeremybcook.client.garmin.model;


public class PulseOxV2DTO {
    private Integer avgValue;
    private Integer minValue;
    private Integer latestValue;
    private String  latestTimestampGmt;
    private String  latestTimestampLocal;
    private Double  avgAltitudeInMeters;

    public Integer getAvgValue()             { return avgValue;             }
    public Integer getMinValue()             { return minValue;             }
    public Integer getLatestValue()          { return latestValue;          }
    public String  getLatestTimestampGmt()   { return latestTimestampGmt;   }
    public String  getLatestTimestampLocal() { return latestTimestampLocal; }
    public Double  getAvgAltitudeInMeters()  { return avgAltitudeInMeters;  }
}
