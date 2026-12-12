package io.github.jeremybcook.client.garmin.model;

import java.util.List;

public class LoggedFoodDTO {
    private Long                customMealId;
    private List<FoodImageDTO>  foodImages;
    private Boolean             foodInactive;
    private FoodMetadataDTO     foodMetaData;
    private String              id;
    private Boolean             isFavorite;
    private String              logCategory;
    private String              logId;
    private String              logSource;
    private String              logTimestamp;
    private String              mealDateTimeWithOffset;
    private Long                mealId;
    private String              mealTime;
    private NutritionContentDTO nutritionContent;
    private Double              servingQty;
    private String              type;

    public Long                getCustomMealId()           { return customMealId;           }
    public List<FoodImageDTO>  getFoodImages()             { return foodImages;             }
    public Boolean             getFoodInactive()           { return foodInactive;           }
    public FoodMetadataDTO     getFoodMetaData()           { return foodMetaData;           }
    public String              getId()                     { return id;                     }
    public Boolean             getIsFavorite()             { return isFavorite;             }
    public String              getLogCategory()            { return logCategory;            }
    public String              getLogId()                  { return logId;                  }
    public String              getLogSource()              { return logSource;              }
    public String              getLogTimestamp()           { return logTimestamp;           }
    public String              getMealDateTimeWithOffset() { return mealDateTimeWithOffset; }
    public Long                getMealId()                 { return mealId;                 }
    public String              getMealTime()               { return mealTime;               }
    public NutritionContentDTO getNutritionContent()       { return nutritionContent;       }
    public Double              getServingQty()             { return servingQty;             }
    public String              getType()                   { return type;                   }
}
