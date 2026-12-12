package io.github.jeremybcook.client.garmin.hrvservice;

import io.github.jeremybcook.client.garmin.Rest;

import java.util.List;
import com.google.gson.reflect.TypeToken;
import io.github.jeremybcook.client.garmin.model.*;

public class HrvDaily {
    public static class Get extends Rest.Builder<Get> {
        private String fromDate;
        private String toDate;

        public Get fromDate(String fromDate) { this.fromDate = fromDate; return this; }
        public Get toDate(String toDate) { this.toDate = toDate; return this; }

        public String getUrl() {
            String path = "/hrv-service/hrv/daily/" + path("fromDate", fromDate) + "/" + path("toDate", toDate) + "";
            return url(path, java.util.Collections.emptyList());
        }

        public HrvDailySummaryDTO get() throws Exception {
            return getJson(getUrl(), new TypeToken<HrvDailySummaryDTO>() {}.getType());
        }
    }
}
