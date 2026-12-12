package io.github.jeremybcook.client.garmin.model;


public class BodyBatteryActivityEventDTO {
    private String  eventType;
    private String  eventStartTimeGmt;
    private Integer timezoneOffset;
    private Long    durationInMilliseconds;
    private Integer bodyBatteryImpact;
    private String  feedbackType;
    private String  shortFeedback;

    public String  getEventType()              { return eventType;              }
    public String  getEventStartTimeGmt()      { return eventStartTimeGmt;      }
    public Integer getTimezoneOffset()         { return timezoneOffset;         }
    public Long    getDurationInMilliseconds() { return durationInMilliseconds; }
    public Integer getBodyBatteryImpact()      { return bodyBatteryImpact;      }
    public String  getFeedbackType()           { return feedbackType;           }
    public String  getShortFeedback()          { return shortFeedback;          }
}
