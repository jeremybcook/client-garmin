package io.github.jeremybcook.client.garmin.model;

import java.util.List;

public class MetadataDTO {
    private Boolean                      isOriginal;
    private ApplicationFormatDTO         fileFormat;
    private String                       lastUpdateDate;
    private String                       uploadedDate;
    private String                       videoUrl;
    private UserInfoDto                  userInfoDto;
    private List<Long>                   childIds;
    private List<String>                 childActivityTypes;
    private List<SensorInfoDTO>          sensors;
    private List<ActivityImageDTO>       activityImages;
    private String                       manufacturer;
    private Integer                      lapCount;
    private Integer                      eBikeMaxAssistModes;
    private Integer                      eBikeBatteryUsage;
    private Integer                      eBikeBatteryRemaining;
    private List<EBikeAssistModeInfoDTO> eBikeAssistModeInfoDTOList;
    private Boolean                      hasRunPowerWindData;
    private CalendarEventInfoDTO         calendarEventInfo;
    private Boolean                      isWheelchair;
    private List<String>                 specializedWorkoutCategories;
    private Boolean                      hasMultiDayActivities;
    private Boolean                      personalRecord;
    private Boolean                      gcj02;
    private Boolean                      runPowerWindDataEnabled;
    private Boolean                      trimmed;
    private Boolean                      manualActivity;
    private Boolean                      elevationCorrected;
    private Boolean                      autoCalcCalories;
    private Boolean                      favorite;

    public Boolean                      getIsOriginal()                   { return isOriginal;                   }
    public ApplicationFormatDTO         getFileFormat()                   { return fileFormat;                   }
    public String                       getLastUpdateDate()               { return lastUpdateDate;               }
    public String                       getUploadedDate()                 { return uploadedDate;                 }
    public String                       getVideoUrl()                     { return videoUrl;                     }
    public UserInfoDto                  getUserInfoDto()                  { return userInfoDto;                  }
    public List<Long>                   getChildIds()                     { return childIds;                     }
    public List<String>                 getChildActivityTypes()           { return childActivityTypes;           }
    public List<SensorInfoDTO>          getSensors()                      { return sensors;                      }
    public List<ActivityImageDTO>       getActivityImages()               { return activityImages;               }
    public String                       getManufacturer()                 { return manufacturer;                 }
    public Integer                      getLapCount()                     { return lapCount;                     }
    public Integer                      getEBikeMaxAssistModes()          { return eBikeMaxAssistModes;          }
    public Integer                      getEBikeBatteryUsage()            { return eBikeBatteryUsage;            }
    public Integer                      getEBikeBatteryRemaining()        { return eBikeBatteryRemaining;        }
    public List<EBikeAssistModeInfoDTO> getEBikeAssistModeInfoDTOList()   { return eBikeAssistModeInfoDTOList;   }
    public Boolean                      getHasRunPowerWindData()          { return hasRunPowerWindData;          }
    public CalendarEventInfoDTO         getCalendarEventInfo()            { return calendarEventInfo;            }
    public Boolean                      getIsWheelchair()                 { return isWheelchair;                 }
    public List<String>                 getSpecializedWorkoutCategories() { return specializedWorkoutCategories; }
    public Boolean                      getHasMultiDayActivities()        { return hasMultiDayActivities;        }
    public Boolean                      getPersonalRecord()               { return personalRecord;               }
    public Boolean                      getGcj02()                        { return gcj02;                        }
    public Boolean                      getRunPowerWindDataEnabled()      { return runPowerWindDataEnabled;      }
    public Boolean                      getTrimmed()                      { return trimmed;                      }
    public Boolean                      getManualActivity()               { return manualActivity;               }
    public Boolean                      getElevationCorrected()           { return elevationCorrected;           }
    public Boolean                      getAutoCalcCalories()             { return autoCalcCalories;             }
    public Boolean                      getFavorite()                     { return favorite;                     }
}
