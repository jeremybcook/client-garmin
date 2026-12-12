package io.github.jeremybcook.client.garmin.usersummaryservice;

import io.github.jeremybcook.client.garmin.Rest;

import java.util.ArrayList;
import java.util.List;
import com.google.gson.reflect.TypeToken;
import io.github.jeremybcook.client.garmin.model.*;

public class DailySummary {
    public static class Get extends Rest.Builder<Get> {
        private String calendarDate;

        public Get calendarDate(String calendarDate) { this.calendarDate = calendarDate; return this; }

        public String getUrl() {
            String path = "/usersummary-service/usersummary/daily";
            List<String> query = new ArrayList<>();
            addQuery(query, "calendarDate", calendarDate);
            return url(path, query);
        }

        public UserDailySummaryDto get() throws Exception {
            return getJson(getUrl(), new TypeToken<UserDailySummaryDto>() {}.getType());
        }
    }
}
