package io.github.jeremybcook.client.garmin.model;


public class GarminUUID {
    private Long   leastSignificantBits;
    private Long   mostSignificantBits;
    private String baseUUID;

    public Long   getLeastSignificantBits() { return leastSignificantBits; }
    public Long   getMostSignificantBits()  { return mostSignificantBits;  }
    public String getBaseUUID()             { return baseUUID;             }
}
