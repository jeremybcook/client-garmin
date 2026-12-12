package io.github.jeremybcook.client.garmin.wellnessservice;

import io.github.jeremybcook.client.garmin.Rest;

import java.util.List;
import com.google.gson.reflect.TypeToken;
import io.github.jeremybcook.client.garmin.model.*;

public class SpO2Acclimation {
    public static class Get extends Rest.Builder<Get> {
        private String calendarDate;

        public Get calendarDate(String calendarDate) { this.calendarDate = calendarDate; return this; }

        public String getUrl() {
            String path = "/wellness-service/wellness/daily/spo2acclimation/" + path("calendarDate", calendarDate) + "";
            return url(path, java.util.Collections.emptyList());
        }

        public DailySpO2AndAcclimationDTO get() throws Exception {
            return getJson(getUrl(), new TypeToken<DailySpO2AndAcclimationDTO>() {}.getType());
        }
    }
}
