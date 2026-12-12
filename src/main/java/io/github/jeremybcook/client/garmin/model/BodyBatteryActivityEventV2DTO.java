package io.github.jeremybcook.client.garmin.model;


public class BodyBatteryActivityEventV2DTO {
    private String  eventType;
    private String  eventStartTimeGmt;
    private String  eventStartTimeLocal;
    private Integer bodyBatteryImpact;
    private String  feedbackType;
    private String  shortFeedback;
    private Long    deviceId;
    private String  activityName;
    private String  activityType;
    private Long    activityId;
    private Integer durationInMillis;

    public String  getEventType()           { return eventType;           }
    public String  getEventStartTimeGmt()   { return eventStartTimeGmt;   }
    public String  getEventStartTimeLocal() { return eventStartTimeLocal; }
    public Integer getBodyBatteryImpact()   { return bodyBatteryImpact;   }
    public String  getFeedbackType()        { return feedbackType;        }
    public String  getShortFeedback()       { return shortFeedback;       }
    public Long    getDeviceId()            { return deviceId;            }
    public String  getActivityName()        { return activityName;        }
    public String  getActivityType()        { return activityType;        }
    public Long    getActivityId()          { return activityId;          }
    public Integer getDurationInMillis()    { return durationInMillis;    }
}
