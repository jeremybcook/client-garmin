package io.github.jeremybcook.client.garmin.model;


public class DetailedMenstrualCycleDayDTO {
    private DailyMenstrualCycleLogDTO dayLog;
    private MenstrualCycleSummaryDTO  daySummary;
    private WeightGoalRangeDTO        weightGoals;

    public DailyMenstrualCycleLogDTO getDayLog()      { return dayLog;      }
    public MenstrualCycleSummaryDTO  getDaySummary()  { return daySummary;  }
    public WeightGoalRangeDTO        getWeightGoals() { return weightGoals; }
}
