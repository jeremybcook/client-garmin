package io.github.jeremybcook.client.garmin.model;

import java.util.List;

public class UserSettingsDTO {
    private String                   displayName;
    private String                   preferredLocale;
    private String                   measurementSystem;
    private DayOfWeekDTO             firstDayOfWeek;
    private String                   numberFormat;
    private UnitFormatDTO            timeFormat;
    private UnitFormatDTO            dateFormat;
    private UnitFormatDTO            powerFormat;
    private UnitFormatDTO            heartRateFormat;
    private String                   timeZone;
    private String                   hydrationMeasurementUnit;
    private List<HydrationContainer> hydrationContainers;
    private String                   glucoseMeasurementUnit;
    private String                   golfDistanceUnit;
    private String                   golfElevationUnit;
    private String                   golfSpeedUnit;
    private Boolean                  wheelchairModeEnabled;
    private List<String>             availableTrainingDays;
    private List<String>             preferredLongTrainingDays;

    public String                   getDisplayName()               { return displayName;               }
    public String                   getPreferredLocale()           { return preferredLocale;           }
    public String                   getMeasurementSystem()         { return measurementSystem;         }
    public DayOfWeekDTO             getFirstDayOfWeek()            { return firstDayOfWeek;            }
    public String                   getNumberFormat()              { return numberFormat;              }
    public UnitFormatDTO            getTimeFormat()                { return timeFormat;                }
    public UnitFormatDTO            getDateFormat()                { return dateFormat;                }
    public UnitFormatDTO            getPowerFormat()               { return powerFormat;               }
    public UnitFormatDTO            getHeartRateFormat()           { return heartRateFormat;           }
    public String                   getTimeZone()                  { return timeZone;                  }
    public String                   getHydrationMeasurementUnit()  { return hydrationMeasurementUnit;  }
    public List<HydrationContainer> getHydrationContainers()       { return hydrationContainers;       }
    public String                   getGlucoseMeasurementUnit()    { return glucoseMeasurementUnit;    }
    public String                   getGolfDistanceUnit()          { return golfDistanceUnit;          }
    public String                   getGolfElevationUnit()         { return golfElevationUnit;         }
    public String                   getGolfSpeedUnit()             { return golfSpeedUnit;             }
    public Boolean                  getWheelchairModeEnabled()     { return wheelchairModeEnabled;     }
    public List<String>             getAvailableTrainingDays()     { return availableTrainingDays;     }
    public List<String>             getPreferredLongTrainingDays() { return preferredLongTrainingDays; }
}
