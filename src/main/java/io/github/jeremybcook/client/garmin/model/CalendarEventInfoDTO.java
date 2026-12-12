package io.github.jeremybcook.client.garmin.model;


public class CalendarEventInfoDTO {
    private Double completionTargetValue;
    private String completionTargetUnitType;
    private Double customGoalValue;
    private String customGoalUnitType;

    public Double getCompletionTargetValue()    { return completionTargetValue;    }
    public String getCompletionTargetUnitType() { return completionTargetUnitType; }
    public Double getCustomGoalValue()          { return customGoalValue;          }
    public String getCustomGoalUnitType()       { return customGoalUnitType;       }
}
