package io.github.jeremybcook.client.garmin.model;

import java.util.List;

public class SummarizedDiveInfoDTO {
    private Double                     weight;
    private UnitDTO                    weightUnit;
    private Double                     visibility;
    private UnitDTO                    visibilityUnit;
    private String                     surfaceCondition;
    private String                     current;
    private Integer                    waterType;
    private Double                     waterDensity;
    private List<SummarizedDiveGasDTO> summarizedDiveGases;
    private Long                       totalSurfaceTime;

    public Double                     getWeight()              { return weight;              }
    public UnitDTO                    getWeightUnit()          { return weightUnit;          }
    public Double                     getVisibility()          { return visibility;          }
    public UnitDTO                    getVisibilityUnit()      { return visibilityUnit;      }
    public String                     getSurfaceCondition()    { return surfaceCondition;    }
    public String                     getCurrent()             { return current;             }
    public Integer                    getWaterType()           { return waterType;           }
    public Double                     getWaterDensity()        { return waterDensity;        }
    public List<SummarizedDiveGasDTO> getSummarizedDiveGases() { return summarizedDiveGases; }
    public Long                       getTotalSurfaceTime()    { return totalSurfaceTime;    }
}
