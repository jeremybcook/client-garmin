package io.github.jeremybcook.client.garmin.model;


public class SleepAlignmentDto {
    private Long    userId;
    private String  calendarDate;
    private Long    deviceId;
    private Boolean isPreferredActivityTracker;
    private Integer sleepNeedBaselineMins;
    private Integer optimalSleepWindowStartMins;
    private Integer optimalSleepWindowEndMins;
    private String  status;
    private Integer optimalSleepWindowMidpointMins;
    private Integer lastSleepMidpointMins;

    public Long    getUserId()                         { return userId;                         }
    public String  getCalendarDate()                   { return calendarDate;                   }
    public Long    getDeviceId()                       { return deviceId;                       }
    public Boolean getIsPreferredActivityTracker()     { return isPreferredActivityTracker;     }
    public Integer getSleepNeedBaselineMins()          { return sleepNeedBaselineMins;          }
    public Integer getOptimalSleepWindowStartMins()    { return optimalSleepWindowStartMins;    }
    public Integer getOptimalSleepWindowEndMins()      { return optimalSleepWindowEndMins;      }
    public String  getStatus()                         { return status;                         }
    public Integer getOptimalSleepWindowMidpointMins() { return optimalSleepWindowMidpointMins; }
    public Integer getLastSleepMidpointMins()          { return lastSleepMidpointMins;          }
}
