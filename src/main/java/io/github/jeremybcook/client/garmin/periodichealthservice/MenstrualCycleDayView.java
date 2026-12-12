package io.github.jeremybcook.client.garmin.periodichealthservice;

import io.github.jeremybcook.client.garmin.Rest;

import java.util.ArrayList;
import java.util.List;
import com.google.gson.reflect.TypeToken;
import io.github.jeremybcook.client.garmin.model.*;

public class MenstrualCycleDayView {
    public static class Get extends Rest.Builder<Get> {
        private String calendarDate;
        private String todayDate;
        private Boolean reducedResponse;
        private Boolean skipbm;
        private Boolean includeAnalysis;

        public Get calendarDate(String calendarDate) { this.calendarDate = calendarDate; return this; }
        public Get todayDate(String todayDate) { this.todayDate = todayDate; return this; }
        public Get reducedResponse(Boolean reducedResponse) { this.reducedResponse = reducedResponse; return this; }
        public Get skipbm(Boolean skipbm) { this.skipbm = skipbm; return this; }
        public Get includeAnalysis(Boolean includeAnalysis) { this.includeAnalysis = includeAnalysis; return this; }

        public String getUrl() {
            String path = "/periodichealth-service/menstrualcycle/dayview/" + path("calendarDate", calendarDate) + "";
            List<String> query = new ArrayList<>();
            addQuery(query, "todayDate", todayDate);
            addQuery(query, "reducedResponse", reducedResponse);
            addQuery(query, "skipbm", skipbm);
            addQuery(query, "includeAnalysis", includeAnalysis);
            return url(path, query);
        }

        public DetailedMenstrualCycleDayDTO get() throws Exception {
            return getJson(getUrl(), new TypeToken<DetailedMenstrualCycleDayDTO>() {}.getType());
        }
    }
}
