package io.github.jeremybcook.client.garmin.model;

import java.util.List;

public class DailyWeightSummary {
    private String              summaryDate;
    private Integer             numOfWeightEntries;
    private Double              minWeight;
    private Double              maxWeight;
    private DateWeightDTO       latestWeight;
    private List<DateWeightDTO> allWeightMetrics;

    public String              getSummaryDate()        { return summaryDate;        }
    public Integer             getNumOfWeightEntries() { return numOfWeightEntries; }
    public Double              getMinWeight()          { return minWeight;          }
    public Double              getMaxWeight()          { return maxWeight;          }
    public DateWeightDTO       getLatestWeight()       { return latestWeight;       }
    public List<DateWeightDTO> getAllWeightMetrics()   { return allWeightMetrics;   }
}
