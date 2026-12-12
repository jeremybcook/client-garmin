package io.github.jeremybcook.client.garmin.model;


public class FoodMetadataDTO {
    private String brandName;
    private String customFoodType;
    private String foodId;
    private String foodImageUrl;
    private String foodName;
    private String foodType;
    private String imageUuid;
    private String languageCode;
    private String regionCode;
    private String source;

    public String getBrandName()      { return brandName;      }
    public String getCustomFoodType() { return customFoodType; }
    public String getFoodId()         { return foodId;         }
    public String getFoodImageUrl()   { return foodImageUrl;   }
    public String getFoodName()       { return foodName;       }
    public String getFoodType()       { return foodType;       }
    public String getImageUuid()      { return imageUuid;      }
    public String getLanguageCode()   { return languageCode;   }
    public String getRegionCode()     { return regionCode;     }
    public String getSource()         { return source;         }
}
