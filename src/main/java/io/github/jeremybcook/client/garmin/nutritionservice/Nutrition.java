package io.github.jeremybcook.client.garmin.nutritionservice;

import io.github.jeremybcook.client.garmin.Rest;

import java.util.ArrayList;
import java.util.List;
import com.google.gson.reflect.TypeToken;
import io.github.jeremybcook.client.garmin.model.*;

public class Nutrition {
    public static class Get extends Rest.Builder<Get> {
        private Boolean includeGoals;
        private Boolean includeNutrition;
        private Boolean includeMedia;
        private Long mealId;
        private String date;

        public Get includeGoals(Boolean includeGoals) { this.includeGoals = includeGoals; return this; }
        public Get includeNutrition(Boolean includeNutrition) { this.includeNutrition = includeNutrition; return this; }
        public Get includeMedia(Boolean includeMedia) { this.includeMedia = includeMedia; return this; }
        public Get mealId(Long mealId) { this.mealId = mealId; return this; }
        public Get date(String date) { this.date = date; return this; }

        public String getUrl() {
            String path = "/nutrition-service/food/logs/" + path("date", date) + "";
            List<String> query = new ArrayList<>();
            addQuery(query, "includeGoals", includeGoals);
            addQuery(query, "includeNutrition", includeNutrition);
            addQuery(query, "includeMedia", includeMedia);
            addQuery(query, "mealId", mealId);
            return url(path, query);
        }

        public DailyNutritionSummaryDTO get() throws Exception {
            return getJson(getUrl(), new TypeToken<DailyNutritionSummaryDTO>() {}.getType());
        }
    }
}
