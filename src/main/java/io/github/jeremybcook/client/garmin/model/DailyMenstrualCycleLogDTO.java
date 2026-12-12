package io.github.jeremybcook.client.garmin.model;

import java.util.List;

public class DailyMenstrualCycleLogDTO {
    private List<BabyMovementDTO> babyMovements;
    private ConnectDate           calendarDate;
    private List<String>          discharge;
    private String                flow;
    private Boolean               hasBabyMovement;
    private Boolean               hasGlucoseLog;
    private List<String>          moods;
    private String                notes;
    private Boolean               ovulationDay;
    private ConnectTimestamp      reportTimestamp;
    private String                sexDrive;
    private String                sexualActivity;
    private List<String>          symptoms;
    private Long                  userProfilePk;

    public List<BabyMovementDTO> getBabyMovements()   { return babyMovements;   }
    public ConnectDate           getCalendarDate()    { return calendarDate;    }
    public List<String>          getDischarge()       { return discharge;       }
    public String                getFlow()            { return flow;            }
    public Boolean               getHasBabyMovement() { return hasBabyMovement; }
    public Boolean               getHasGlucoseLog()   { return hasGlucoseLog;   }
    public List<String>          getMoods()           { return moods;           }
    public String                getNotes()           { return notes;           }
    public Boolean               getOvulationDay()    { return ovulationDay;    }
    public ConnectTimestamp      getReportTimestamp() { return reportTimestamp; }
    public String                getSexDrive()        { return sexDrive;        }
    public String                getSexualActivity()  { return sexualActivity;  }
    public List<String>          getSymptoms()        { return symptoms;        }
    public Long                  getUserProfilePk()   { return userProfilePk;   }
}
