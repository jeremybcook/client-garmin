package io.github.jeremybcook.client.garmin.model;

import java.util.List;

public class DiveInfoDTO {
    private Double           weight;
    private UnitDTO          weightUnit;
    private String           exposureSuit;
    private Double           suitThickness;
    private Double           visibility;
    private UnitDTO          visibilityUnit;
    private String           surfaceCondition;
    private String           current;
    private String           entryType;
    private String           equipments;
    private String           buddy;
    private DiveSettingsDTO  diveSettings;
    private List<DiveGasDTO> diveGases;
    private Long             totalSurfaceTime;

    public Double           getWeight()           { return weight;           }
    public UnitDTO          getWeightUnit()       { return weightUnit;       }
    public String           getExposureSuit()     { return exposureSuit;     }
    public Double           getSuitThickness()    { return suitThickness;    }
    public Double           getVisibility()       { return visibility;       }
    public UnitDTO          getVisibilityUnit()   { return visibilityUnit;   }
    public String           getSurfaceCondition() { return surfaceCondition; }
    public String           getCurrent()          { return current;          }
    public String           getEntryType()        { return entryType;        }
    public String           getEquipments()       { return equipments;       }
    public String           getBuddy()            { return buddy;            }
    public DiveSettingsDTO  getDiveSettings()     { return diveSettings;     }
    public List<DiveGasDTO> getDiveGases()        { return diveGases;        }
    public Long             getTotalSurfaceTime() { return totalSurfaceTime; }
}
