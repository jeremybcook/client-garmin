package io.github.jeremybcook.client.garmin.model;


public class SleepNeedDTO {
    private Long    userProfilePk;
    private String  calendarDate;
    private Long    deviceId;
    private String  timestampGmt;
    private Integer baseline;
    private Integer actual;
    private String  feedback;
    private String  trainingFeedback;
    private String  sleepHistoryAdjustment;
    private String  hrvAdjustment;
    private String  napAdjustment;
    private Boolean displayedForTheDay;
    private Integer recommendedBedtimeStartMins;
    private Integer recommendedBedtimeEndMins;
    private Boolean preferredActivityTracker;

    public Long    getUserProfilePk()               { return userProfilePk;               }
    public String  getCalendarDate()                { return calendarDate;                }
    public Long    getDeviceId()                    { return deviceId;                    }
    public String  getTimestampGmt()                { return timestampGmt;                }
    public Integer getBaseline()                    { return baseline;                    }
    public Integer getActual()                      { return actual;                      }
    public String  getFeedback()                    { return feedback;                    }
    public String  getTrainingFeedback()            { return trainingFeedback;            }
    public String  getSleepHistoryAdjustment()      { return sleepHistoryAdjustment;      }
    public String  getHrvAdjustment()               { return hrvAdjustment;               }
    public String  getNapAdjustment()               { return napAdjustment;               }
    public Boolean getDisplayedForTheDay()          { return displayedForTheDay;          }
    public Integer getRecommendedBedtimeStartMins() { return recommendedBedtimeStartMins; }
    public Integer getRecommendedBedtimeEndMins()   { return recommendedBedtimeEndMins;   }
    public Boolean getPreferredActivityTracker()    { return preferredActivityTracker;    }
}
