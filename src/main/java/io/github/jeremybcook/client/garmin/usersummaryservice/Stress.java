package io.github.jeremybcook.client.garmin.usersummaryservice;

import io.github.jeremybcook.client.garmin.Rest;

import java.util.List;
import com.google.gson.reflect.TypeToken;
import io.github.jeremybcook.client.garmin.model.*;

public class Stress {
    public static class Get extends Rest.Builder<Get> {
        private String startDate;
        private String endDate;

        public Get startDate(String startDate) { this.startDate = startDate; return this; }
        public Get endDate(String endDate) { this.endDate = endDate; return this; }

        public String getUrl() {
            String path = "/usersummary-service/stats/stress/daily/" + path("startDate", startDate) + "/" + path("endDate", endDate) + "";
            return url(path, java.util.Collections.emptyList());
        }

        public List<MultiValueWellnessChartItemDTO> get() throws Exception {
            return getJson(getUrl(), new TypeToken<List<MultiValueWellnessChartItemDTO>>() {}.getType());
        }
    }
}
