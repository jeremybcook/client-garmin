package io.github.jeremybcook.client.garmin.metricsservice;

import io.github.jeremybcook.client.garmin.Rest;

import java.util.ArrayList;
import java.util.List;
import com.google.gson.reflect.TypeToken;
import io.github.jeremybcook.client.garmin.model.*;

public class MaxMet {
    public static class Get extends Rest.Builder<Get> {
        private String startDate;
        private String endDate;
        private List<String> sport;

        public Get startDate(String startDate) { this.startDate = startDate; return this; }
        public Get endDate(String endDate) { this.endDate = endDate; return this; }
        public Get sport(List<String> sport) { this.sport = sport; return this; }

        public String getUrl() {
            String path = "/metrics-service/metrics/maxmet/daily/" + path("startDate", startDate) + "/" + path("endDate", endDate) + "";
            List<String> query = new ArrayList<>();
            addQuery(query, "sport", sport);
            return url(path, query);
        }

        public List<MaxMetDTO> get() throws Exception {
            return getJson(getUrl(), new TypeToken<List<MaxMetDTO>>() {}.getType());
        }
    }
}
