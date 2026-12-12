package io.github.jeremybcook.client.garmin.model;

import java.util.List;

public class FoodDTO {
    private List<FoodImageDTO>        foodImages;
    private FoodMetadataDTO           foodMetaData;
    private Boolean                   isFavorite;
    private List<NutritionContentDTO> nutritionContents;

    public List<FoodImageDTO>        getFoodImages()        { return foodImages;        }
    public FoodMetadataDTO           getFoodMetaData()      { return foodMetaData;      }
    public Boolean                   getIsFavorite()        { return isFavorite;        }
    public List<NutritionContentDTO> getNutritionContents() { return nutritionContents; }
}
