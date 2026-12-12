package io.github.jeremybcook.client.garmin.model;


public class MealDTO {
    private String            defaultMealName;
    private Integer           displayOrder;
    private LocalTime         endTime;
    private NutritionGoalsDTO goals;
    private Long              mealId;
    private Integer           mealIndex;
    private String            mealName;
    private LocalTime         startTime;
    private Boolean           translated;

    public String            getDefaultMealName() { return defaultMealName; }
    public Integer           getDisplayOrder()    { return displayOrder;    }
    public LocalTime         getEndTime()         { return endTime;         }
    public NutritionGoalsDTO getGoals()           { return goals;           }
    public Long              getMealId()          { return mealId;          }
    public Integer           getMealIndex()       { return mealIndex;       }
    public String            getMealName()        { return mealName;        }
    public LocalTime         getStartTime()       { return startTime;       }
    public Boolean           getTranslated()      { return translated;      }
}
