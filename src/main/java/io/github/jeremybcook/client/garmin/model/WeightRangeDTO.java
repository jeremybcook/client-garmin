package io.github.jeremybcook.client.garmin.model;

import java.util.List;

public class WeightRangeDTO {
    private List<DailyWeightSummary> dailyWeightSummaries;
    private WeightAverageDTO         totalAverage;
    private DateWeightDTO            previousDateWeight;
    private DateWeightDTO            nextDateWeight;

    public List<DailyWeightSummary> getDailyWeightSummaries() { return dailyWeightSummaries; }
    public WeightAverageDTO         getTotalAverage()         { return totalAverage;         }
    public DateWeightDTO            getPreviousDateWeight()   { return previousDateWeight;   }
    public DateWeightDTO            getNextDateWeight()       { return nextDateWeight;       }
}
