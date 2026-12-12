package io.github.jeremybcook.client.garmin.model;


public class DailyNapDTO {
    private Long    userProfilePK;
    private Long    deviceId;
    private String  calendarDate;
    private Integer napTimeSec;
    private String  napStartTimestampGMT;
    private String  napEndTimestampGMT;
    private String  napFeedback;
    private Integer napSource;
    private Integer napStartTimeOffset;
    private Integer napEndTimeOffset;
    private String  createTimestampGMT;
    private String  updateTimestampGMT;

    public Long    getUserProfilePK()        { return userProfilePK;        }
    public Long    getDeviceId()             { return deviceId;             }
    public String  getCalendarDate()         { return calendarDate;         }
    public Integer getNapTimeSec()           { return napTimeSec;           }
    public String  getNapStartTimestampGMT() { return napStartTimestampGMT; }
    public String  getNapEndTimestampGMT()   { return napEndTimestampGMT;   }
    public String  getNapFeedback()          { return napFeedback;          }
    public Integer getNapSource()            { return napSource;            }
    public Integer getNapStartTimeOffset()   { return napStartTimeOffset;   }
    public Integer getNapEndTimeOffset()     { return napEndTimeOffset;     }
    public String  getCreateTimestampGMT()   { return createTimestampGMT;   }
    public String  getUpdateTimestampGMT()   { return updateTimestampGMT;   }
}
