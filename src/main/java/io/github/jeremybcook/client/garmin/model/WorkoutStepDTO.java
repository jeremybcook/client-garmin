package io.github.jeremybcook.client.garmin.model;


public class WorkoutStepDTO {
    private Integer stepIndex;
    private String  name;
    private String  intensity;
    private String  durationType;
    private Double  durationValue;
    private String  targetType;
    private Double  targetValue;
    private Double  targetValueLow;
    private Double  targetValueHigh;
    private String  notes;
    private String  equipmentType;
    private String  exerciseCategory;
    private String  exerciseName;
    private Double  exerciseWeightValue;
    private String  weightDisplayUnit;

    public Integer getStepIndex()           { return stepIndex;           }
    public String  getName()                { return name;                }
    public String  getIntensity()           { return intensity;           }
    public String  getDurationType()        { return durationType;        }
    public Double  getDurationValue()       { return durationValue;       }
    public String  getTargetType()          { return targetType;          }
    public Double  getTargetValue()         { return targetValue;         }
    public Double  getTargetValueLow()      { return targetValueLow;      }
    public Double  getTargetValueHigh()     { return targetValueHigh;     }
    public String  getNotes()               { return notes;               }
    public String  getEquipmentType()       { return equipmentType;       }
    public String  getExerciseCategory()    { return exerciseCategory;    }
    public String  getExerciseName()        { return exerciseName;        }
    public Double  getExerciseWeightValue() { return exerciseWeightValue; }
    public String  getWeightDisplayUnit()   { return weightDisplayUnit;   }
}
