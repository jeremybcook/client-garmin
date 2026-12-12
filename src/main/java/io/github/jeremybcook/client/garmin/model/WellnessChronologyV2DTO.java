package io.github.jeremybcook.client.garmin.model;


public class WellnessChronologyV2DTO {
    private String  startTimestampGmt;
    private String  startTimestampLocal;
    private String  endTimestampGmt;
    private String  endTimestampLocal;
    private Integer totalDurationInMillis;

    public String  getStartTimestampGmt()     { return startTimestampGmt;     }
    public String  getStartTimestampLocal()   { return startTimestampLocal;   }
    public String  getEndTimestampGmt()       { return endTimestampGmt;       }
    public String  getEndTimestampLocal()     { return endTimestampLocal;     }
    public Integer getTotalDurationInMillis() { return totalDurationInMillis; }
}
