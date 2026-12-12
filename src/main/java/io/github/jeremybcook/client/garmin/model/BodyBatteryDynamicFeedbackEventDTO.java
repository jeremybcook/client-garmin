package io.github.jeremybcook.client.garmin.model;


public class BodyBatteryDynamicFeedbackEventDTO {
    private String eventTimestampGmt;
    private String bodyBatteryLevel;
    private String feedbackShortType;
    private String feedbackLongType;

    public String getEventTimestampGmt() { return eventTimestampGmt; }
    public String getBodyBatteryLevel()  { return bodyBatteryLevel;  }
    public String getFeedbackShortType() { return feedbackShortType; }
    public String getFeedbackLongType()  { return feedbackLongType;  }
}
