package io.github.jeremybcook.client.garmin.model;


public class MovementValueV2DTO {
    private Integer goal;
    private Integer value;
    private Double  distanceInMeters;

    public Integer getGoal()             { return goal;             }
    public Integer getValue()            { return value;            }
    public Double  getDistanceInMeters() { return distanceInMeters; }
}
