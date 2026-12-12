package io.github.jeremybcook.client.garmin.model;

import java.util.List;

public class HrvChartDTO {
    private Long                userProfilePk;
    private HrvSummaryDTO       hrvSummary;
    private List<HrvReadingDTO> hrvReadings;
    private String              startTimestampGMT;
    private String              endTimestampGMT;
    private String              startTimestampLocal;
    private String              endTimestampLocal;
    private String              sleepStartTimestampGMT;
    private String              sleepEndTimestampGMT;
    private String              sleepStartTimestampLocal;
    private String              sleepEndTimestampLocal;

    public Long                getUserProfilePk()            { return userProfilePk;            }
    public HrvSummaryDTO       getHrvSummary()               { return hrvSummary;               }
    public List<HrvReadingDTO> getHrvReadings()              { return hrvReadings;              }
    public String              getStartTimestampGMT()        { return startTimestampGMT;        }
    public String              getEndTimestampGMT()          { return endTimestampGMT;          }
    public String              getStartTimestampLocal()      { return startTimestampLocal;      }
    public String              getEndTimestampLocal()        { return endTimestampLocal;        }
    public String              getSleepStartTimestampGMT()   { return sleepStartTimestampGMT;   }
    public String              getSleepEndTimestampGMT()     { return sleepEndTimestampGMT;     }
    public String              getSleepStartTimestampLocal() { return sleepStartTimestampLocal; }
    public String              getSleepEndTimestampLocal()   { return sleepEndTimestampLocal;   }
}
