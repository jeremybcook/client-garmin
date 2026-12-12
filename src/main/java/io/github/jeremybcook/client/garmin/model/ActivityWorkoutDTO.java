package io.github.jeremybcook.client.garmin.model;

import java.util.List;

public class ActivityWorkoutDTO {
    private Integer              index;
    private String               workoutName;
    private String               timeCreated;
    private String               sport;
    private String               manufacturer;
    private Integer              multisportSet;
    private List<WorkoutStepDTO> steps;
    private String               workoutPhrase;

    public Integer              getIndex()         { return index;         }
    public String               getWorkoutName()   { return workoutName;   }
    public String               getTimeCreated()   { return timeCreated;   }
    public String               getSport()         { return sport;         }
    public String               getManufacturer()  { return manufacturer;  }
    public Integer              getMultisportSet() { return multisportSet; }
    public List<WorkoutStepDTO> getSteps()         { return steps;         }
    public String               getWorkoutPhrase() { return workoutPhrase; }
}
