package io.github.jeremybcook.client.garmin.model;

import java.util.List;

public class BodyBatteryV2DTO {
    private Integer                             minValue;
    private Integer                             maxValue;
    private Integer                             chargedValue;
    private Integer                             drainedValue;
    private Integer                             latestValue;
    private Integer                             endOfDayValue;
    private String                              featureVersion;
    private BodyBatteryDynamicFeedbackEventDTO  dynamicFeedbackEvent;
    private BodyBatteryDynamicFeedbackEventDTO  endOfDayDynamicFeedbackEvent;
    private List<BodyBatteryActivityEventV2DTO> activityEvents;

    public Integer                             getMinValue()                     { return minValue;                     }
    public Integer                             getMaxValue()                     { return maxValue;                     }
    public Integer                             getChargedValue()                 { return chargedValue;                 }
    public Integer                             getDrainedValue()                 { return drainedValue;                 }
    public Integer                             getLatestValue()                  { return latestValue;                  }
    public Integer                             getEndOfDayValue()                { return endOfDayValue;                }
    public String                              getFeatureVersion()               { return featureVersion;               }
    public BodyBatteryDynamicFeedbackEventDTO  getDynamicFeedbackEvent()         { return dynamicFeedbackEvent;         }
    public BodyBatteryDynamicFeedbackEventDTO  getEndOfDayDynamicFeedbackEvent() { return endOfDayDynamicFeedbackEvent; }
    public List<BodyBatteryActivityEventV2DTO> getActivityEvents()               { return activityEvents;               }
}
