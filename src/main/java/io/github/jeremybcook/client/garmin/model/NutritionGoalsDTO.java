package io.github.jeremybcook.client.garmin.model;


public class NutritionGoalsDTO {
    private Integer adjustedCalories;
    private Double  adjustedCarbs;
    private Double  adjustedFat;
    private Double  adjustedProtein;
    private Integer calories;
    private Double  carbs;
    private Double  fat;
    private Double  protein;

    public Integer getAdjustedCalories() { return adjustedCalories; }
    public Double  getAdjustedCarbs()    { return adjustedCarbs;    }
    public Double  getAdjustedFat()      { return adjustedFat;      }
    public Double  getAdjustedProtein()  { return adjustedProtein;  }
    public Integer getCalories()         { return calories;         }
    public Double  getCarbs()            { return carbs;            }
    public Double  getFat()              { return fat;              }
    public Double  getProtein()          { return protein;          }
}
