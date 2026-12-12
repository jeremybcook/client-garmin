package io.github.jeremybcook.client.garmin.sleepservice;

import io.github.jeremybcook.client.garmin.Rest;

import java.util.ArrayList;
import java.util.List;
import com.google.gson.reflect.TypeToken;
import io.github.jeremybcook.client.garmin.model.*;

public class DailySleepSummaries {
    public static class Get extends Rest.Builder<Get> {
        private String startDate;
        private String endDate;

        public Get startDate(String startDate) { this.startDate = startDate; return this; }
        public Get endDate(String endDate) { this.endDate = endDate; return this; }

        public String getUrl() {
            String path = "/sleep-service/sleep/dailySleepSummariesByDate";
            List<String> query = new ArrayList<>();
            addQuery(query, "startDate", startDate);
            addQuery(query, "endDate", endDate);
            return url(path, query);
        }

        public List<DailySleepDTO> get() throws Exception {
            return getJson(getUrl(), new TypeToken<List<DailySleepDTO>>() {}.getType());
        }
    }
}
