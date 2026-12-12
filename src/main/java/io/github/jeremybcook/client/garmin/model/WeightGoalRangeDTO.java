package io.github.jeremybcook.client.garmin.model;


public class WeightGoalRangeDTO {
    private Double  highWeightGoalInGrams;
    private Double  lowWeightGoalInGrams;
    private Integer weekNum;

    public Double  getHighWeightGoalInGrams() { return highWeightGoalInGrams; }
    public Double  getLowWeightGoalInGrams()  { return lowWeightGoalInGrams;  }
    public Integer getWeekNum()               { return weekNum;               }
}
