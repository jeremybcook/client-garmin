package io.github.jeremybcook.client.garmin.model;


public class ThinNutritionContentDTO {
    private Integer calories;
    private Double  caloriesPercentage;
    private Double  carbs;
    private Double  protein;
    private Double  fat;

    public Integer getCalories()           { return calories;           }
    public Double  getCaloriesPercentage() { return caloriesPercentage; }
    public Double  getCarbs()              { return carbs;              }
    public Double  getProtein()            { return protein;            }
    public Double  getFat()                { return fat;                }
}
