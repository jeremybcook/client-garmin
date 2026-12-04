package jbc.client.garmin.goalservice;

import jbc.client.garmin.Rest;

import java.util.List;
import com.google.gson.reflect.TypeToken;
import jbc.client.garmin.model.*;

public class WeightGoals {
    public static class Get extends Rest.Builder<Get> {
        private String startDate;
        private String endDate;

        public Get startDate(String startDate) { this.startDate = startDate; return this; }
        public Get endDate(String endDate) { this.endDate = endDate; return this; }

        public String getUrl() {
            String path = "/goal-service/goal/user/effective/weightgoal/" + path("startDate", startDate) + "/" + path("endDate", endDate) + "";
            return url(path, java.util.Collections.emptyList());
        }

        public UserGoalsRangeDTO get() throws Exception {
            return getJson(getUrl(), new TypeToken<UserGoalsRangeDTO>() {}.getType());
        }
    }
}
