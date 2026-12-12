package io.github.jeremybcook.client.garmin.model;

import java.util.List;
import com.google.gson.JsonObject;

public class DailySpO2AndAcclimationDTO {
    private Long                                          userProfilePK;
    private String                                        calendarDate;
    private String                                        startTimestampGMT;
    private String                                        endTimestampGMT;
    private String                                        startTimestampLocal;
    private String                                        endTimestampLocal;
    private String                                        sleepStartTimestampGMT;
    private String                                        sleepEndTimestampGMT;
    private String                                        sleepStartTimestampLocal;
    private String                                        sleepEndTimestampLocal;
    private String                                        tomorrowSleepStartTimestampGMT;
    private String                                        tomorrowSleepEndTimestampGMT;
    private String                                        tomorrowSleepStartTimestampLocal;
    private String                                        tomorrowSleepEndTimestampLocal;
    private Double                                        averageSpO2;
    private Integer                                       lowestSpO2;
    private Double                                        lastSevenDaysAvgSpO2;
    private Integer                                       latestSpO2;
    private String                                        latestSpO2TimestampGMT;
    private String                                        latestSpO2TimestampLocal;
    private Double                                        avgSleepSpO2;
    private Double                                        avgTomorrowSleepSpO2;
    private List<SPO2ValueDescriptorDTO>                  spO2SingleValuesDescriptorList;
    private List<List<JsonObject>>                        spO2SingleValues;
    private List<SPO2AcclimationValueDescriptorDTO>       spO2HourlyAveragesDescriptorList;
    private List<List<JsonObject>>                        spO2HourlyAverages;
    private List<MonitoringEnvironmentValueDescriptorDTO> monitoringEnvironmentValuesDescriptorList;
    private List<List<JsonObject>>                        monitoringEnvironmentValues;

    public Long                                          getUserProfilePK()                             { return userProfilePK;                             }
    public String                                        getCalendarDate()                              { return calendarDate;                              }
    public String                                        getStartTimestampGMT()                         { return startTimestampGMT;                         }
    public String                                        getEndTimestampGMT()                           { return endTimestampGMT;                           }
    public String                                        getStartTimestampLocal()                       { return startTimestampLocal;                       }
    public String                                        getEndTimestampLocal()                         { return endTimestampLocal;                         }
    public String                                        getSleepStartTimestampGMT()                    { return sleepStartTimestampGMT;                    }
    public String                                        getSleepEndTimestampGMT()                      { return sleepEndTimestampGMT;                      }
    public String                                        getSleepStartTimestampLocal()                  { return sleepStartTimestampLocal;                  }
    public String                                        getSleepEndTimestampLocal()                    { return sleepEndTimestampLocal;                    }
    public String                                        getTomorrowSleepStartTimestampGMT()            { return tomorrowSleepStartTimestampGMT;            }
    public String                                        getTomorrowSleepEndTimestampGMT()              { return tomorrowSleepEndTimestampGMT;              }
    public String                                        getTomorrowSleepStartTimestampLocal()          { return tomorrowSleepStartTimestampLocal;          }
    public String                                        getTomorrowSleepEndTimestampLocal()            { return tomorrowSleepEndTimestampLocal;            }
    public Double                                        getAverageSpO2()                               { return averageSpO2;                               }
    public Integer                                       getLowestSpO2()                                { return lowestSpO2;                                }
    public Double                                        getLastSevenDaysAvgSpO2()                      { return lastSevenDaysAvgSpO2;                      }
    public Integer                                       getLatestSpO2()                                { return latestSpO2;                                }
    public String                                        getLatestSpO2TimestampGMT()                    { return latestSpO2TimestampGMT;                    }
    public String                                        getLatestSpO2TimestampLocal()                  { return latestSpO2TimestampLocal;                  }
    public Double                                        getAvgSleepSpO2()                              { return avgSleepSpO2;                              }
    public Double                                        getAvgTomorrowSleepSpO2()                      { return avgTomorrowSleepSpO2;                      }
    public List<SPO2ValueDescriptorDTO>                  getSpO2SingleValuesDescriptorList()            { return spO2SingleValuesDescriptorList;            }
    public List<List<JsonObject>>                        getSpO2SingleValues()                          { return spO2SingleValues;                          }
    public List<SPO2AcclimationValueDescriptorDTO>       getSpO2HourlyAveragesDescriptorList()          { return spO2HourlyAveragesDescriptorList;          }
    public List<List<JsonObject>>                        getSpO2HourlyAverages()                        { return spO2HourlyAverages;                        }
    public List<MonitoringEnvironmentValueDescriptorDTO> getMonitoringEnvironmentValuesDescriptorList() { return monitoringEnvironmentValuesDescriptorList; }
    public List<List<JsonObject>>                        getMonitoringEnvironmentValues()               { return monitoringEnvironmentValues;               }
}
