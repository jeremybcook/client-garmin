package io.github.jeremybcook.client.garmin.wellnessservice;

import io.github.jeremybcook.client.garmin.Rest;

import java.util.ArrayList;
import java.util.List;
import com.google.gson.reflect.TypeToken;
import io.github.jeremybcook.client.garmin.model.*;

public class BodyBattery {
    public static class Get extends Rest.Builder<Get> {
        private String startDate;
        private String endDate;
        private Integer chunks;

        public Get startDate(String startDate) { this.startDate = startDate; return this; }
        public Get endDate(String endDate) { this.endDate = endDate; return this; }
        public Get chunks(Integer chunks) { this.chunks = chunks; return this; }

        public String getUrl() {
            String path = "/wellness-service/wellness/bodyBattery/reports/daily";
            List<String> query = new ArrayList<>();
            addQuery(query, "startDate", startDate);
            addQuery(query, "endDate", endDate);
            addQuery(query, "chunks", chunks);
            return url(path, query);
        }

        public List<BodyBatteryDailyReportDTO> get() throws Exception {
            return getJson(getUrl(), new TypeToken<List<BodyBatteryDailyReportDTO>>() {}.getType());
        }
    }
}
