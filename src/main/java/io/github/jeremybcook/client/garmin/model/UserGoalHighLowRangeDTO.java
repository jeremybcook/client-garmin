package io.github.jeremybcook.client.garmin.model;


public class UserGoalHighLowRangeDTO {
    private String      userGoalCategory;
    private String      userGoalType;
    private ConnectDate startDate;
    private ConnectDate endDate;
    private Double      lowWeightGoalInGrams;
    private Double      highWeightGoalInGrams;
    private Integer     weekNum;
    private String      trackingPeriodType;

    public String      getUserGoalCategory()      { return userGoalCategory;      }
    public String      getUserGoalType()          { return userGoalType;          }
    public ConnectDate getStartDate()             { return startDate;             }
    public ConnectDate getEndDate()               { return endDate;               }
    public Double      getLowWeightGoalInGrams()  { return lowWeightGoalInGrams;  }
    public Double      getHighWeightGoalInGrams() { return highWeightGoalInGrams; }
    public Integer     getWeekNum()               { return weekNum;               }
    public String      getTrackingPeriodType()    { return trackingPeriodType;    }
}
