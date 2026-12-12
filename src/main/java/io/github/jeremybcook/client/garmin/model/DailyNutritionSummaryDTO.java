package io.github.jeremybcook.client.garmin.model;

import java.util.List;

public class DailyNutritionSummaryDTO {
    private ThinNutritionContentDTO dailyNutritionContent;
    private NutritionGoalsDTO       dailyNutritionGoals;
    private LocalTime               dayEndTime;
    private LocalTime               dayStartTime;
    private List<FoodDTO>           loggedFoodsWithServingSizes;
    private String                  mealDate;
    private List<MealDetailsDTO>    mealDetails;

    public ThinNutritionContentDTO getDailyNutritionContent()       { return dailyNutritionContent;       }
    public NutritionGoalsDTO       getDailyNutritionGoals()         { return dailyNutritionGoals;         }
    public LocalTime               getDayEndTime()                  { return dayEndTime;                  }
    public LocalTime               getDayStartTime()                { return dayStartTime;                }
    public List<FoodDTO>           getLoggedFoodsWithServingSizes() { return loggedFoodsWithServingSizes; }
    public String                  getMealDate()                    { return mealDate;                    }
    public List<MealDetailsDTO>    getMealDetails()                 { return mealDetails;                 }
}
