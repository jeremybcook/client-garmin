package io.github.jeremybcook.client.garmin.wellnessservice;

import io.github.jeremybcook.client.garmin.Rest;

import java.util.ArrayList;
import java.util.List;
import com.google.gson.reflect.TypeToken;
import io.github.jeremybcook.client.garmin.model.*;

public class DailyHeartRate {
    public static class Get extends Rest.Builder<Get> {
        private String date;

        public Get date(String date) { this.date = date; return this; }

        public String getUrl() {
            String path = "/wellness-service/wellness/dailyHeartRate";
            List<String> query = new ArrayList<>();
            addQuery(query, "date", date);
            return url(path, query);
        }

        public DailyHeartRateDTO get() throws Exception {
            return getJson(getUrl(), new TypeToken<DailyHeartRateDTO>() {}.getType());
        }
    }
}
