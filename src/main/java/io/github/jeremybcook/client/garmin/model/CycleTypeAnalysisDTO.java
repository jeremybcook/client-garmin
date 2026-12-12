package io.github.jeremybcook.client.garmin.model;


public class CycleTypeAnalysisDTO {
    private Integer     cycleLengthDeviationDays;
    private ConnectDate cycleStartDate;
    private String      cycleType;
    private Integer     cycleVariability;
    private String      cycleVariabilityClassifier;
    private Integer     follicularLengthDeviationDays;
    private Boolean     hasAmenorrhea;
    private Boolean     isAtypical;
    private Integer     lutealLengthDeviationDays;
    private Integer     medianCycleLength;
    private String      medianCycleLengthClassifier;
    private Integer     periodLengthDeviationDays;
    private Integer     prolongedPeriods;
    private String      prolongedPeriodsClassifier;

    public Integer     getCycleLengthDeviationDays()      { return cycleLengthDeviationDays;      }
    public ConnectDate getCycleStartDate()                { return cycleStartDate;                }
    public String      getCycleType()                     { return cycleType;                     }
    public Integer     getCycleVariability()              { return cycleVariability;              }
    public String      getCycleVariabilityClassifier()    { return cycleVariabilityClassifier;    }
    public Integer     getFollicularLengthDeviationDays() { return follicularLengthDeviationDays; }
    public Boolean     getHasAmenorrhea()                 { return hasAmenorrhea;                 }
    public Boolean     getIsAtypical()                    { return isAtypical;                    }
    public Integer     getLutealLengthDeviationDays()     { return lutealLengthDeviationDays;     }
    public Integer     getMedianCycleLength()             { return medianCycleLength;             }
    public String      getMedianCycleLengthClassifier()   { return medianCycleLengthClassifier;   }
    public Integer     getPeriodLengthDeviationDays()     { return periodLengthDeviationDays;     }
    public Integer     getProlongedPeriods()              { return prolongedPeriods;              }
    public String      getProlongedPeriodsClassifier()    { return prolongedPeriodsClassifier;    }
}
