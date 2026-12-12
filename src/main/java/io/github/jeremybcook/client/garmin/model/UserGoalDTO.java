package io.github.jeremybcook.client.garmin.model;


public class UserGoalDTO {
    private String           userGoalCategory;
    private String           userGoalType;
    private ConnectDate      startDate;
    private ConnectDate      endDate;
    private String           goalName;
    private Double           goalValue;
    private ConnectDate      updateDate;
    private ConnectTimestamp createDate;
    private String           trackingPeriodType;

    public String           getUserGoalCategory()   { return userGoalCategory;   }
    public String           getUserGoalType()       { return userGoalType;       }
    public ConnectDate      getStartDate()          { return startDate;          }
    public ConnectDate      getEndDate()            { return endDate;            }
    public String           getGoalName()           { return goalName;           }
    public Double           getGoalValue()          { return goalValue;          }
    public ConnectDate      getUpdateDate()         { return updateDate;         }
    public ConnectTimestamp getCreateDate()         { return createDate;         }
    public String           getTrackingPeriodType() { return trackingPeriodType; }
}
