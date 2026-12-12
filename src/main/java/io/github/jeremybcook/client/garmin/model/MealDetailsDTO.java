package io.github.jeremybcook.client.garmin.model;

import java.util.List;

public class MealDetailsDTO {
    private List<LoggedFoodDTO>     loggedFoods;
    private MealDTO                 meal;
    private ThinNutritionContentDTO mealNutritionContent;
    private NutritionGoalsDTO       mealNutritionGoals;

    public List<LoggedFoodDTO>     getLoggedFoods()          { return loggedFoods;          }
    public MealDTO                 getMeal()                 { return meal;                 }
    public ThinNutritionContentDTO getMealNutritionContent() { return mealNutritionContent; }
    public NutritionGoalsDTO       getMealNutritionGoals()   { return mealNutritionGoals;   }
}
