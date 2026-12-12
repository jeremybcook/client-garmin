package io.github.jeremybcook.client.garmin.model;

import java.util.List;

public class MenstrualCycleSummaryDTO {
    private MenstrualCycleAnalysisDTO analysis;
    private Integer                   currentPhase;
    private String                    cycleType;
    private Integer                   dayInCycle;
    private Integer                   daysUntilNextPhase;
    private ConnectDate               deliveryDate;
    private ConnectDate               dueDate;
    private Integer                   educationContentMod;
    private ConnectDate               endDate;
    private String                    feedbackPhrase;
    private Integer                   fertileWindowStart;
    private Boolean                   isSkinTempMct;
    private Integer                   lengthOfCurrentPhase;
    private Integer                   lengthOfFertileWindow;
    private Integer                   lutealPhaseStart;
    private Integer                   numberOfWeek;
    private List<OverlapCycle>        overlapCycleList;
    private Integer                   periodLength;
    private Boolean                   predictedCycle;
    private Integer                   predictedCycleLength;
    private ConnectDate               predictedOvulationDate;
    private Boolean                   pregnancyCycle;
    private ConnectDate               startDate;

    public MenstrualCycleAnalysisDTO getAnalysis()               { return analysis;               }
    public Integer                   getCurrentPhase()           { return currentPhase;           }
    public String                    getCycleType()              { return cycleType;              }
    public Integer                   getDayInCycle()             { return dayInCycle;             }
    public Integer                   getDaysUntilNextPhase()     { return daysUntilNextPhase;     }
    public ConnectDate               getDeliveryDate()           { return deliveryDate;           }
    public ConnectDate               getDueDate()                { return dueDate;                }
    public Integer                   getEducationContentMod()    { return educationContentMod;    }
    public ConnectDate               getEndDate()                { return endDate;                }
    public String                    getFeedbackPhrase()         { return feedbackPhrase;         }
    public Integer                   getFertileWindowStart()     { return fertileWindowStart;     }
    public Boolean                   getIsSkinTempMct()          { return isSkinTempMct;          }
    public Integer                   getLengthOfCurrentPhase()   { return lengthOfCurrentPhase;   }
    public Integer                   getLengthOfFertileWindow()  { return lengthOfFertileWindow;  }
    public Integer                   getLutealPhaseStart()       { return lutealPhaseStart;       }
    public Integer                   getNumberOfWeek()           { return numberOfWeek;           }
    public List<OverlapCycle>        getOverlapCycleList()       { return overlapCycleList;       }
    public Integer                   getPeriodLength()           { return periodLength;           }
    public Boolean                   getPredictedCycle()         { return predictedCycle;         }
    public Integer                   getPredictedCycleLength()   { return predictedCycleLength;   }
    public ConnectDate               getPredictedOvulationDate() { return predictedOvulationDate; }
    public Boolean                   getPregnancyCycle()         { return pregnancyCycle;         }
    public ConnectDate               getStartDate()              { return startDate;              }
}
