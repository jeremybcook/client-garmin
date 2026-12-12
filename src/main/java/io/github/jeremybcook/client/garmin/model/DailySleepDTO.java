package io.github.jeremybcook.client.garmin.model;

import java.util.List;
import com.google.gson.JsonObject;

public class DailySleepDTO {
    private Long              id;
    private Long              userProfilePK;
    private String            calendarDate;
    private Integer           sleepTimeSeconds;
    private Integer           napTimeSeconds;
    private Boolean           sleepWindowConfirmed;
    private String            sleepWindowConfirmationType;
    private String            sleepStartTimestampGMT;
    private String            sleepEndTimestampGMT;
    private String            sleepStartTimestampLocal;
    private String            sleepEndTimestampLocal;
    private String            autoSleepStartTimestampGMT;
    private String            autoSleepEndTimestampGMT;
    private String            sleepQualityTypePK;
    private String            sleepResultTypePK;
    private Integer           unmeasurableSleepSeconds;
    private Integer           deepSleepSeconds;
    private Integer           lightSleepSeconds;
    private Integer           remSleepSeconds;
    private Integer           awakeSleepSeconds;
    private Boolean           deviceRemCapable;
    private Boolean           sleepFromDevice;
    private Double            averageSpO2Value;
    private Integer           lowestSpO2Value;
    private Integer           highestSpO2Value;
    private Integer           numberOfEventsBelowThreshold;
    private Double            averageSpO2HRSleep;
    private Integer           spo2Threshold;
    private Double            averageRespirationValue;
    private Double            lowestRespirationValue;
    private Double            highestRespirationValue;
    private Integer           awakeCount;
    private Double            avgSleepStress;
    private String            ageGroup;
    private Double            avgHeartRate;
    private String            sleepScoreFeedback;
    private String            sleepScoreInsight;
    private String            sleepScorePersonalizedInsight;
    private JsonObject        sleepScores;
    private String            userNote;
    private String            kidSleepNote;
    private Integer           sleepVersion;
    private SleepNeedDTO      sleepNeed;
    private SleepNeedDTO      nextSleepNeed;
    private List<DailyNapDTO> dailyNapDTOS;
    private String            breathingDisruptionSeverity;
    private SleepAlignmentDto sleepAlignment;

    public Long              getId()                            { return id;                            }
    public Long              getUserProfilePK()                 { return userProfilePK;                 }
    public String            getCalendarDate()                  { return calendarDate;                  }
    public Integer           getSleepTimeSeconds()              { return sleepTimeSeconds;              }
    public Integer           getNapTimeSeconds()                { return napTimeSeconds;                }
    public Boolean           getSleepWindowConfirmed()          { return sleepWindowConfirmed;          }
    public String            getSleepWindowConfirmationType()   { return sleepWindowConfirmationType;   }
    public String            getSleepStartTimestampGMT()        { return sleepStartTimestampGMT;        }
    public String            getSleepEndTimestampGMT()          { return sleepEndTimestampGMT;          }
    public String            getSleepStartTimestampLocal()      { return sleepStartTimestampLocal;      }
    public String            getSleepEndTimestampLocal()        { return sleepEndTimestampLocal;        }
    public String            getAutoSleepStartTimestampGMT()    { return autoSleepStartTimestampGMT;    }
    public String            getAutoSleepEndTimestampGMT()      { return autoSleepEndTimestampGMT;      }
    public String            getSleepQualityTypePK()            { return sleepQualityTypePK;            }
    public String            getSleepResultTypePK()             { return sleepResultTypePK;             }
    public Integer           getUnmeasurableSleepSeconds()      { return unmeasurableSleepSeconds;      }
    public Integer           getDeepSleepSeconds()              { return deepSleepSeconds;              }
    public Integer           getLightSleepSeconds()             { return lightSleepSeconds;             }
    public Integer           getRemSleepSeconds()               { return remSleepSeconds;               }
    public Integer           getAwakeSleepSeconds()             { return awakeSleepSeconds;             }
    public Boolean           getDeviceRemCapable()              { return deviceRemCapable;              }
    public Boolean           getSleepFromDevice()               { return sleepFromDevice;               }
    public Double            getAverageSpO2Value()              { return averageSpO2Value;              }
    public Integer           getLowestSpO2Value()               { return lowestSpO2Value;               }
    public Integer           getHighestSpO2Value()              { return highestSpO2Value;              }
    public Integer           getNumberOfEventsBelowThreshold()  { return numberOfEventsBelowThreshold;  }
    public Double            getAverageSpO2HRSleep()            { return averageSpO2HRSleep;            }
    public Integer           getSpo2Threshold()                 { return spo2Threshold;                 }
    public Double            getAverageRespirationValue()       { return averageRespirationValue;       }
    public Double            getLowestRespirationValue()        { return lowestRespirationValue;        }
    public Double            getHighestRespirationValue()       { return highestRespirationValue;       }
    public Integer           getAwakeCount()                    { return awakeCount;                    }
    public Double            getAvgSleepStress()                { return avgSleepStress;                }
    public String            getAgeGroup()                      { return ageGroup;                      }
    public Double            getAvgHeartRate()                  { return avgHeartRate;                  }
    public String            getSleepScoreFeedback()            { return sleepScoreFeedback;            }
    public String            getSleepScoreInsight()             { return sleepScoreInsight;             }
    public String            getSleepScorePersonalizedInsight() { return sleepScorePersonalizedInsight; }
    public JsonObject        getSleepScores()                   { return sleepScores;                   }
    public String            getUserNote()                      { return userNote;                      }
    public String            getKidSleepNote()                  { return kidSleepNote;                  }
    public Integer           getSleepVersion()                  { return sleepVersion;                  }
    public SleepNeedDTO      getSleepNeed()                     { return sleepNeed;                     }
    public SleepNeedDTO      getNextSleepNeed()                 { return nextSleepNeed;                 }
    public List<DailyNapDTO> getDailyNapDTOS()                  { return dailyNapDTOS;                  }
    public String            getBreathingDisruptionSeverity()   { return breathingDisruptionSeverity;   }
    public SleepAlignmentDto getSleepAlignment()                { return sleepAlignment;                }
}
