package io.github.jeremybcook.client.garmin.model;

import java.util.List;

public class FitnessAgeComponent {
    private Double       value;
    private Double       targetValue;
    private Double       improvementValue;
    private Double       potentialAge;
    private Double       priority;
    private Boolean      stale;
    private List<String> staleInputs;
    private String       lastMeasurementDate;
    private Integer      numOfWeeksForIm;

    public Double       getValue()               { return value;               }
    public Double       getTargetValue()         { return targetValue;         }
    public Double       getImprovementValue()    { return improvementValue;    }
    public Double       getPotentialAge()        { return potentialAge;        }
    public Double       getPriority()            { return priority;            }
    public Boolean      getStale()               { return stale;               }
    public List<String> getStaleInputs()         { return staleInputs;         }
    public String       getLastMeasurementDate() { return lastMeasurementDate; }
    public Integer      getNumOfWeeksForIm()     { return numOfWeeksForIm;     }
}
