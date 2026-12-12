package io.github.jeremybcook.client.garmin.model;


public class SummarizedExerciseSet {
    private String  category;
    private String  subCategory;
    private Integer reps;
    private Integer volume;
    private Double  duration;
    private Integer sets;
    private Integer maxWeight;
    private Double  peakPower;
    private Double  concentricMeanVelocity;

    public String  getCategory()               { return category;               }
    public String  getSubCategory()            { return subCategory;            }
    public Integer getReps()                   { return reps;                   }
    public Integer getVolume()                 { return volume;                 }
    public Double  getDuration()               { return duration;               }
    public Integer getSets()                   { return sets;                   }
    public Integer getMaxWeight()              { return maxWeight;              }
    public Double  getPeakPower()              { return peakPower;              }
    public Double  getConcentricMeanVelocity() { return concentricMeanVelocity; }
}
