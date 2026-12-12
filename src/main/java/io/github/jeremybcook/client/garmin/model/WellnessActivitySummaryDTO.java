package io.github.jeremybcook.client.garmin.model;

import java.util.List;

public class WellnessActivitySummaryDTO {
    private Long                     userProfilePk;
    private GarminUUID               activityUuid;
    private ConnectDate              calendarDate;
    private Long                     rulePK;
    private String                   activityName;
    private String                   notes;
    private String                   wellnessActivityType;
    private ConnectTimestamp         startTimestampGMT;
    private ConnectTimestamp         endTimestampGMT;
    private ConnectTimestamp         startTimestampLocal;
    private ConnectTimestamp         endTimestampLocal;
    private List<SummaryTypeDataDTO> summaryTypeDataList;
    private List<TimeInZoneDTO>      timeInZoneList;
    private DeviceMetaDataDTO        deviceMetaData;

    public Long                     getUserProfilePk()        { return userProfilePk;        }
    public GarminUUID               getActivityUuid()         { return activityUuid;         }
    public ConnectDate              getCalendarDate()         { return calendarDate;         }
    public Long                     getRulePK()               { return rulePK;               }
    public String                   getActivityName()         { return activityName;         }
    public String                   getNotes()                { return notes;                }
    public String                   getWellnessActivityType() { return wellnessActivityType; }
    public ConnectTimestamp         getStartTimestampGMT()    { return startTimestampGMT;    }
    public ConnectTimestamp         getEndTimestampGMT()      { return endTimestampGMT;      }
    public ConnectTimestamp         getStartTimestampLocal()  { return startTimestampLocal;  }
    public ConnectTimestamp         getEndTimestampLocal()    { return endTimestampLocal;    }
    public List<SummaryTypeDataDTO> getSummaryTypeDataList()  { return summaryTypeDataList;  }
    public List<TimeInZoneDTO>      getTimeInZoneList()       { return timeInZoneList;       }
    public DeviceMetaDataDTO        getDeviceMetaData()       { return deviceMetaData;       }
}
