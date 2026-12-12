package io.github.jeremybcook.client.garmin.wellnessactivityservice;

import io.github.jeremybcook.client.garmin.Rest;

import java.util.List;
import com.google.gson.reflect.TypeToken;
import io.github.jeremybcook.client.garmin.model.*;

public class WellnessActivitySummary {
    public static class Get extends Rest.Builder<Get> {
        private String fromDate;
        private String untilDate;

        public Get fromDate(String fromDate) { this.fromDate = fromDate; return this; }
        public Get untilDate(String untilDate) { this.untilDate = untilDate; return this; }

        public String getUrl() {
            String path = "/wellnessactivity-service/activity/summary/range/" + path("fromDate", fromDate) + "/" + path("untilDate", untilDate) + "";
            return url(path, java.util.Collections.emptyList());
        }

        public List<WellnessActivitySummaryDTO> get() throws Exception {
            return getJson(getUrl(), new TypeToken<List<WellnessActivitySummaryDTO>>() {}.getType());
        }
    }
}
