package io.github.jeremybcook.client.garmin.model;

import java.util.List;

public class UserGoalsRangeDTO {
    private List<UserGoalDTO>             userGoals;
    private List<UserGoalHighLowRangeDTO> userGoalRanges;

    public List<UserGoalDTO>             getUserGoals()      { return userGoals;      }
    public List<UserGoalHighLowRangeDTO> getUserGoalRanges() { return userGoalRanges; }
}
