package io.github.jeremybcook.client.garmin.fitnessageservice;

import io.github.jeremybcook.client.garmin.Rest;

import java.util.ArrayList;
import java.util.List;
import com.google.gson.reflect.TypeToken;
import io.github.jeremybcook.client.garmin.model.*;

public class FitnessAge {
    public static class Get extends Rest.Builder<Get> {
        private String calendarDate;
        private Boolean fullHistoryScan;

        public Get calendarDate(String calendarDate) { this.calendarDate = calendarDate; return this; }
        public Get fullHistoryScan(Boolean fullHistoryScan) { this.fullHistoryScan = fullHistoryScan; return this; }

        public String getUrl() {
            String path = "/fitnessage-service/fitnessage/v2/" + path("calendarDate", calendarDate) + "";
            List<String> query = new ArrayList<>();
            addQuery(query, "fullHistoryScan", fullHistoryScan);
            return url(path, query);
        }

        public List<FitnessAgeDTO> get() throws Exception {
            return getJson(getUrl(), new TypeToken<List<FitnessAgeDTO>>() {}.getType());
        }
    }
}
