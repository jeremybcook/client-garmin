package io.github.jeremybcook.client.garmin.model;


public class StepsDailyStatDTO {
    private String  calendarDate;
    private Integer totalSteps;
    private Integer totalDistance;
    private Integer stepGoal;

    public String  getCalendarDate()  { return calendarDate;  }
    public Integer getTotalSteps()    { return totalSteps;    }
    public Integer getTotalDistance() { return totalDistance; }
    public Integer getStepGoal()      { return stepGoal;      }
}
