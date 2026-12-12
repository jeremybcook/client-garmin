package io.github.jeremybcook.client.garmin.model;


public class MovementV2DTO {
    private MovementValueV2DTO steps;
    private MovementValueV2DTO pushes;
    private MovementValueV2DTO floorsAscended;
    private MovementValueV2DTO floorsDescended;

    public MovementValueV2DTO getSteps()           { return steps;           }
    public MovementValueV2DTO getPushes()          { return pushes;          }
    public MovementValueV2DTO getFloorsAscended()  { return floorsAscended;  }
    public MovementValueV2DTO getFloorsDescended() { return floorsDescended; }
}
