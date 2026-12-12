package io.github.jeremybcook.client.garmin.model;


public class TimeInZoneDTO {
    private Integer zoneNumber;
    private Integer millisInZone;
    private Integer zoneLowBoundary;

    public Integer getZoneNumber()      { return zoneNumber;      }
    public Integer getMillisInZone()    { return millisInZone;    }
    public Integer getZoneLowBoundary() { return zoneLowBoundary; }
}
