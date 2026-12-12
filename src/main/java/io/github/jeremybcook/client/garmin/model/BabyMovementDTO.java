package io.github.jeremybcook.client.garmin.model;


public class BabyMovementDTO {
    private Integer          count;
    private Integer          duration;
    private String           movementType;
    private ConnectTimestamp startTimestamp;

    public Integer          getCount()          { return count;          }
    public Integer          getDuration()       { return duration;       }
    public String           getMovementType()   { return movementType;   }
    public ConnectTimestamp getStartTimestamp() { return startTimestamp; }
}
