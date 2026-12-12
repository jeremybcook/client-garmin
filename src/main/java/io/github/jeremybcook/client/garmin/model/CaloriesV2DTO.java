package io.github.jeremybcook.client.garmin.model;


public class CaloriesV2DTO {
    private Integer burnedResting;
    private Integer burnedActive;
    private Integer burnedTotal;
    private Integer consumedGoal;
    private Integer consumedValue;
    private Integer consumedRemaining;

    public Integer getBurnedResting()     { return burnedResting;     }
    public Integer getBurnedActive()      { return burnedActive;      }
    public Integer getBurnedTotal()       { return burnedTotal;       }
    public Integer getConsumedGoal()      { return consumedGoal;      }
    public Integer getConsumedValue()     { return consumedValue;     }
    public Integer getConsumedRemaining() { return consumedRemaining; }
}
