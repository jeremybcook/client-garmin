package io.github.jeremybcook.client.garmin.model;


public class UserDailyHydrationDTO {
    private Long   userId;
    private String calendarDate;
    private Double valueInML;
    private Double goalInML;
    private String lastEntryTimestampLocal;
    private Double sweatLossInML;
    private Double activityIntakeInML;

    public Long   getUserId()                  { return userId;                  }
    public String getCalendarDate()            { return calendarDate;            }
    public Double getValueInML()               { return valueInML;               }
    public Double getGoalInML()                { return goalInML;                }
    public String getLastEntryTimestampLocal() { return lastEntryTimestampLocal; }
    public Double getSweatLossInML()           { return sweatLossInML;           }
    public Double getActivityIntakeInML()      { return activityIntakeInML;      }
}
