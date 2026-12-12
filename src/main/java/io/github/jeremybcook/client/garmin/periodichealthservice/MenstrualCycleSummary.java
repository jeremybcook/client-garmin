package io.github.jeremybcook.client.garmin.periodichealthservice;

import io.github.jeremybcook.client.garmin.Rest;

import java.util.List;
import com.google.gson.reflect.TypeToken;
import io.github.jeremybcook.client.garmin.model.*;

public class MenstrualCycleSummary {
    public static class Get extends Rest.Builder<Get> {
        private String calendarDate;

        public Get calendarDate(String calendarDate) { this.calendarDate = calendarDate; return this; }

        public String getUrl() {
            String path = "/periodichealth-service/menstrualcycle/summary/" + path("calendarDate", calendarDate) + "";
            return url(path, java.util.Collections.emptyList());
        }

        public MenstrualCycleSummaryDTO get() throws Exception {
            return getJson(getUrl(), new TypeToken<MenstrualCycleSummaryDTO>() {}.getType());
        }
    }
}
