package io.github.jeremybcook.client.garmin.model;

import com.google.gson.JsonObject;

public class FitnessAgeDTO {
    private Integer    chronologicalAge;
    private Double     fitnessAge;
    private Double     achievableFitnessAge;
    private Double     previousFitnessAge;
    private JsonObject components;
    private String     lastUpdated;
    private String     invalidReason;

    public Integer    getChronologicalAge()     { return chronologicalAge;     }
    public Double     getFitnessAge()           { return fitnessAge;           }
    public Double     getAchievableFitnessAge() { return achievableFitnessAge; }
    public Double     getPreviousFitnessAge()   { return previousFitnessAge;   }
    public JsonObject getComponents()           { return components;           }
    public String     getLastUpdated()          { return lastUpdated;          }
    public String     getInvalidReason()        { return invalidReason;        }
}
