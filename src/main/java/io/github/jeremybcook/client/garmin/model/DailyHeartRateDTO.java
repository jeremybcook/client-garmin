package io.github.jeremybcook.client.garmin.model;

import java.util.List;
import com.google.gson.JsonObject;

public class DailyHeartRateDTO {
    private Long                              userProfilePK;
    private ConnectDate                       calendarDate;
    private ConnectTimestamp                  startTimestampGMT;
    private ConnectTimestamp                  endTimestampGMT;
    private ConnectTimestamp                  startTimestampLocal;
    private ConnectTimestamp                  endTimestampLocal;
    private Integer                           maxHeartRate;
    private Integer                           minHeartRate;
    private Integer                           restingHeartRate;
    private Integer                           lastSevenDaysAvgRestingHeartRate;
    private Integer                           abnormalHrThresholdValue;
    private Integer                           lowAbnormalHrThresholdValue;
    private List<List<JsonObject>>            abnormalHRValuesArray;
    private List<HeartRateValueDescriptorDTO> heartRateValueDescriptors;
    private List<List<JsonObject>>            heartRateValues;

    public Long                              getUserProfilePK()                    { return userProfilePK;                    }
    public ConnectDate                       getCalendarDate()                     { return calendarDate;                     }
    public ConnectTimestamp                  getStartTimestampGMT()                { return startTimestampGMT;                }
    public ConnectTimestamp                  getEndTimestampGMT()                  { return endTimestampGMT;                  }
    public ConnectTimestamp                  getStartTimestampLocal()              { return startTimestampLocal;              }
    public ConnectTimestamp                  getEndTimestampLocal()                { return endTimestampLocal;                }
    public Integer                           getMaxHeartRate()                     { return maxHeartRate;                     }
    public Integer                           getMinHeartRate()                     { return minHeartRate;                     }
    public Integer                           getRestingHeartRate()                 { return restingHeartRate;                 }
    public Integer                           getLastSevenDaysAvgRestingHeartRate() { return lastSevenDaysAvgRestingHeartRate; }
    public Integer                           getAbnormalHrThresholdValue()         { return abnormalHrThresholdValue;         }
    public Integer                           getLowAbnormalHrThresholdValue()      { return lowAbnormalHrThresholdValue;      }
    public List<List<JsonObject>>            getAbnormalHRValuesArray()            { return abnormalHRValuesArray;            }
    public List<HeartRateValueDescriptorDTO> getHeartRateValueDescriptors()        { return heartRateValueDescriptors;        }
    public List<List<JsonObject>>            getHeartRateValues()                  { return heartRateValues;                  }
}
