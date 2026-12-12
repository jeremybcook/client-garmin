package io.github.jeremybcook.client.garmin.model;

import java.util.List;

public class UserDailySummaryDto {
    private Long                               userProfileId;
    private String                             displayName;
    private Double                             totalKilocalories;
    private Double                             activeKilocalories;
    private Double                             bmrKilocalories;
    private Double                             consumedKilocalories;
    private Double                             remainingKilocalories;
    private Integer                            totalSteps;
    private Integer                            netCalorieGoal;
    private Integer                            totalDistanceMeters;
    private Integer                            wellnessDistanceMeters;
    private Long                               userDailySummaryId;
    private String                             calendarDate;
    private String                             uuid;
    private Integer                            dailyStepGoal;
    private Integer                            dailyPushesGoal;
    private Integer                            totalPushDistance;
    private Integer                            totalPushes;
    private String                             wellnessStartTimeGmt;
    private String                             wellnessStartTimeLocal;
    private String                             wellnessEndTimeGmt;
    private String                             wellnessEndTimeLocal;
    private Long                               durationInMilliseconds;
    private String                             wellnessDescription;
    private Integer                            highlyActiveSeconds;
    private Integer                            activeSeconds;
    private Integer                            sedentarySeconds;
    private Integer                            sleepingSeconds;
    private Boolean                            includesWellnessData;
    private Boolean                            includesActivityData;
    private Boolean                            includesCalorieConsumedData;
    private Integer                            moderateIntensityMinutes;
    private Integer                            vigorousIntensityMinutes;
    private Double                             floorsAscendedInMeters;
    private Double                             floorsDescendedInMeters;
    private Double                             floorsAscended;
    private Double                             floorsDescended;
    private Integer                            intensityMinutesGoal;
    private Integer                            userFloorsAscendedGoal;
    private Integer                            minHeartRate;
    private Integer                            maxHeartRate;
    private Integer                            restingHeartRate;
    private Integer                            lastSevenDaysAvgRestingHeartRate;
    private String                             source;
    private Integer                            averageStressLevel;
    private Integer                            maxStressLevel;
    private Integer                            stressDuration;
    private Integer                            restStressDuration;
    private Integer                            activityStressDuration;
    private Integer                            uncategorizedStressDuration;
    private Integer                            totalStressDuration;
    private Integer                            lowStressDuration;
    private Integer                            mediumStressDuration;
    private Integer                            highStressDuration;
    private Double                             stressPercentage;
    private Double                             restStressPercentage;
    private Double                             activityStressPercentage;
    private Double                             uncategorizedStressPercentage;
    private Double                             lowStressPercentage;
    private Double                             mediumStressPercentage;
    private Double                             highStressPercentage;
    private String                             stressQualifier;
    private Integer                            measurableAwakeDuration;
    private Integer                            measurableAsleepDuration;
    private String                             lastSyncTimestampGMT;
    private Integer                            minAvgHeartRate;
    private Integer                            maxAvgHeartRate;
    private Integer                            bodyBatteryChargedValue;
    private Integer                            bodyBatteryDrainedValue;
    private Integer                            bodyBatteryHighestValue;
    private Integer                            bodyBatteryLowestValue;
    private Integer                            bodyBatteryMostRecentValue;
    private Integer                            bodyBatteryDuringSleep;
    private Integer                            bodyBatteryAtWakeTime;
    private Double                             bodyBatteryVersion;
    private Integer                            abnormalHeartRateAlertsCount;
    private Double                             averageSpo2;
    private Integer                            lowestSpo2;
    private Integer                            latestSpo2;
    private String                             latestSpo2ReadingTimeGmt;
    private String                             latestSpo2ReadingTimeLocal;
    private Double                             averageMonitoringEnvironmentAltitude;
    private BodyBatteryDynamicFeedbackEventDTO bodyBatteryDynamicFeedbackEvent;
    private BodyBatteryDynamicFeedbackEventDTO endOfDayBodyBatteryDynamicFeedbackEvent;
    private List<BodyBatteryActivityEventDTO>  bodyBatteryActivityEventList;
    private Boolean                            isJetLagDay;
    private String                             jetLagTripName;
    private Double                             hydrationValueInML;
    private Double                             hydrationGoalInML;
    private Double                             avgWakingRespirationValue;
    private Double                             highestRespirationValue;
    private Double                             lowestRespirationValue;
    private Double                             latestRespirationValue;
    private String                             latestRespirationTimeGMT;
    private Integer                            respirationAlgorithmVersion;

    public Long                               getUserProfileId()                           { return userProfileId;                           }
    public String                             getDisplayName()                             { return displayName;                             }
    public Double                             getTotalKilocalories()                       { return totalKilocalories;                       }
    public Double                             getActiveKilocalories()                      { return activeKilocalories;                      }
    public Double                             getBmrKilocalories()                         { return bmrKilocalories;                         }
    public Double                             getConsumedKilocalories()                    { return consumedKilocalories;                    }
    public Double                             getRemainingKilocalories()                   { return remainingKilocalories;                   }
    public Integer                            getTotalSteps()                              { return totalSteps;                              }
    public Integer                            getNetCalorieGoal()                          { return netCalorieGoal;                          }
    public Integer                            getTotalDistanceMeters()                     { return totalDistanceMeters;                     }
    public Integer                            getWellnessDistanceMeters()                  { return wellnessDistanceMeters;                  }
    public Long                               getUserDailySummaryId()                      { return userDailySummaryId;                      }
    public String                             getCalendarDate()                            { return calendarDate;                            }
    public String                             getUuid()                                    { return uuid;                                    }
    public Integer                            getDailyStepGoal()                           { return dailyStepGoal;                           }
    public Integer                            getDailyPushesGoal()                         { return dailyPushesGoal;                         }
    public Integer                            getTotalPushDistance()                       { return totalPushDistance;                       }
    public Integer                            getTotalPushes()                             { return totalPushes;                             }
    public String                             getWellnessStartTimeGmt()                    { return wellnessStartTimeGmt;                    }
    public String                             getWellnessStartTimeLocal()                  { return wellnessStartTimeLocal;                  }
    public String                             getWellnessEndTimeGmt()                      { return wellnessEndTimeGmt;                      }
    public String                             getWellnessEndTimeLocal()                    { return wellnessEndTimeLocal;                    }
    public Long                               getDurationInMilliseconds()                  { return durationInMilliseconds;                  }
    public String                             getWellnessDescription()                     { return wellnessDescription;                     }
    public Integer                            getHighlyActiveSeconds()                     { return highlyActiveSeconds;                     }
    public Integer                            getActiveSeconds()                           { return activeSeconds;                           }
    public Integer                            getSedentarySeconds()                        { return sedentarySeconds;                        }
    public Integer                            getSleepingSeconds()                         { return sleepingSeconds;                         }
    public Boolean                            getIncludesWellnessData()                    { return includesWellnessData;                    }
    public Boolean                            getIncludesActivityData()                    { return includesActivityData;                    }
    public Boolean                            getIncludesCalorieConsumedData()             { return includesCalorieConsumedData;             }
    public Integer                            getModerateIntensityMinutes()                { return moderateIntensityMinutes;                }
    public Integer                            getVigorousIntensityMinutes()                { return vigorousIntensityMinutes;                }
    public Double                             getFloorsAscendedInMeters()                  { return floorsAscendedInMeters;                  }
    public Double                             getFloorsDescendedInMeters()                 { return floorsDescendedInMeters;                 }
    public Double                             getFloorsAscended()                          { return floorsAscended;                          }
    public Double                             getFloorsDescended()                         { return floorsDescended;                         }
    public Integer                            getIntensityMinutesGoal()                    { return intensityMinutesGoal;                    }
    public Integer                            getUserFloorsAscendedGoal()                  { return userFloorsAscendedGoal;                  }
    public Integer                            getMinHeartRate()                            { return minHeartRate;                            }
    public Integer                            getMaxHeartRate()                            { return maxHeartRate;                            }
    public Integer                            getRestingHeartRate()                        { return restingHeartRate;                        }
    public Integer                            getLastSevenDaysAvgRestingHeartRate()        { return lastSevenDaysAvgRestingHeartRate;        }
    public String                             getSource()                                  { return source;                                  }
    public Integer                            getAverageStressLevel()                      { return averageStressLevel;                      }
    public Integer                            getMaxStressLevel()                          { return maxStressLevel;                          }
    public Integer                            getStressDuration()                          { return stressDuration;                          }
    public Integer                            getRestStressDuration()                      { return restStressDuration;                      }
    public Integer                            getActivityStressDuration()                  { return activityStressDuration;                  }
    public Integer                            getUncategorizedStressDuration()             { return uncategorizedStressDuration;             }
    public Integer                            getTotalStressDuration()                     { return totalStressDuration;                     }
    public Integer                            getLowStressDuration()                       { return lowStressDuration;                       }
    public Integer                            getMediumStressDuration()                    { return mediumStressDuration;                    }
    public Integer                            getHighStressDuration()                      { return highStressDuration;                      }
    public Double                             getStressPercentage()                        { return stressPercentage;                        }
    public Double                             getRestStressPercentage()                    { return restStressPercentage;                    }
    public Double                             getActivityStressPercentage()                { return activityStressPercentage;                }
    public Double                             getUncategorizedStressPercentage()           { return uncategorizedStressPercentage;           }
    public Double                             getLowStressPercentage()                     { return lowStressPercentage;                     }
    public Double                             getMediumStressPercentage()                  { return mediumStressPercentage;                  }
    public Double                             getHighStressPercentage()                    { return highStressPercentage;                    }
    public String                             getStressQualifier()                         { return stressQualifier;                         }
    public Integer                            getMeasurableAwakeDuration()                 { return measurableAwakeDuration;                 }
    public Integer                            getMeasurableAsleepDuration()                { return measurableAsleepDuration;                }
    public String                             getLastSyncTimestampGMT()                    { return lastSyncTimestampGMT;                    }
    public Integer                            getMinAvgHeartRate()                         { return minAvgHeartRate;                         }
    public Integer                            getMaxAvgHeartRate()                         { return maxAvgHeartRate;                         }
    public Integer                            getBodyBatteryChargedValue()                 { return bodyBatteryChargedValue;                 }
    public Integer                            getBodyBatteryDrainedValue()                 { return bodyBatteryDrainedValue;                 }
    public Integer                            getBodyBatteryHighestValue()                 { return bodyBatteryHighestValue;                 }
    public Integer                            getBodyBatteryLowestValue()                  { return bodyBatteryLowestValue;                  }
    public Integer                            getBodyBatteryMostRecentValue()              { return bodyBatteryMostRecentValue;              }
    public Integer                            getBodyBatteryDuringSleep()                  { return bodyBatteryDuringSleep;                  }
    public Integer                            getBodyBatteryAtWakeTime()                   { return bodyBatteryAtWakeTime;                   }
    public Double                             getBodyBatteryVersion()                      { return bodyBatteryVersion;                      }
    public Integer                            getAbnormalHeartRateAlertsCount()            { return abnormalHeartRateAlertsCount;            }
    public Double                             getAverageSpo2()                             { return averageSpo2;                             }
    public Integer                            getLowestSpo2()                              { return lowestSpo2;                              }
    public Integer                            getLatestSpo2()                              { return latestSpo2;                              }
    public String                             getLatestSpo2ReadingTimeGmt()                { return latestSpo2ReadingTimeGmt;                }
    public String                             getLatestSpo2ReadingTimeLocal()              { return latestSpo2ReadingTimeLocal;              }
    public Double                             getAverageMonitoringEnvironmentAltitude()    { return averageMonitoringEnvironmentAltitude;    }
    public BodyBatteryDynamicFeedbackEventDTO getBodyBatteryDynamicFeedbackEvent()         { return bodyBatteryDynamicFeedbackEvent;         }
    public BodyBatteryDynamicFeedbackEventDTO getEndOfDayBodyBatteryDynamicFeedbackEvent() { return endOfDayBodyBatteryDynamicFeedbackEvent; }
    public List<BodyBatteryActivityEventDTO>  getBodyBatteryActivityEventList()            { return bodyBatteryActivityEventList;            }
    public Boolean                            getIsJetLagDay()                             { return isJetLagDay;                             }
    public String                             getJetLagTripName()                          { return jetLagTripName;                          }
    public Double                             getHydrationValueInML()                      { return hydrationValueInML;                      }
    public Double                             getHydrationGoalInML()                       { return hydrationGoalInML;                       }
    public Double                             getAvgWakingRespirationValue()               { return avgWakingRespirationValue;               }
    public Double                             getHighestRespirationValue()                 { return highestRespirationValue;                 }
    public Double                             getLowestRespirationValue()                  { return lowestRespirationValue;                  }
    public Double                             getLatestRespirationValue()                  { return latestRespirationValue;                  }
    public String                             getLatestRespirationTimeGMT()                { return latestRespirationTimeGMT;                }
    public Integer                            getRespirationAlgorithmVersion()             { return respirationAlgorithmVersion;             }
}
