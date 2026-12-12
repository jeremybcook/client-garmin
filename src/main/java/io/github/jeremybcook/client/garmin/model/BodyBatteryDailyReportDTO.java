package io.github.jeremybcook.client.garmin.model;

import java.util.List;
import com.google.gson.JsonObject;

public class BodyBatteryDailyReportDTO {
    private String                              date;
    private Integer                             charged;
    private Integer                             drained;
    private String                              startTimestampGMT;
    private String                              endTimestampGMT;
    private String                              startTimestampLocal;
    private String                              endTimestampLocal;
    private List<List<JsonObject>>              bodyBatteryValuesArray;
    private List<BodyBatteryValueDescriptorDTO> bodyBatteryValueDescriptorDTOList;
    private BodyBatteryDynamicFeedbackEventDTO  bodyBatteryDynamicFeedbackEvent;
    private List<BodyBatteryActivityEventDTO>   bodyBatteryActivityEvent;
    private BodyBatteryDynamicFeedbackEventDTO  endOfDayBodyBatteryDynamicFeedbackEvent;

    public String                              getDate()                                    { return date;                                    }
    public Integer                             getCharged()                                 { return charged;                                 }
    public Integer                             getDrained()                                 { return drained;                                 }
    public String                              getStartTimestampGMT()                       { return startTimestampGMT;                       }
    public String                              getEndTimestampGMT()                         { return endTimestampGMT;                         }
    public String                              getStartTimestampLocal()                     { return startTimestampLocal;                     }
    public String                              getEndTimestampLocal()                       { return endTimestampLocal;                       }
    public List<List<JsonObject>>              getBodyBatteryValuesArray()                  { return bodyBatteryValuesArray;                  }
    public List<BodyBatteryValueDescriptorDTO> getBodyBatteryValueDescriptorDTOList()       { return bodyBatteryValueDescriptorDTOList;       }
    public BodyBatteryDynamicFeedbackEventDTO  getBodyBatteryDynamicFeedbackEvent()         { return bodyBatteryDynamicFeedbackEvent;         }
    public List<BodyBatteryActivityEventDTO>   getBodyBatteryActivityEvent()                { return bodyBatteryActivityEvent;                }
    public BodyBatteryDynamicFeedbackEventDTO  getEndOfDayBodyBatteryDynamicFeedbackEvent() { return endOfDayBodyBatteryDynamicFeedbackEvent; }
}
