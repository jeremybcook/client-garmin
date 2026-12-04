package jbc.client.garmin.sleepservice;

import jbc.client.garmin.Rest;

import java.util.ArrayList;
import java.util.List;
import com.google.gson.reflect.TypeToken;
import jbc.client.garmin.model.*;

public class DailySleep {
    public static class Get extends Rest.Builder<Get> {
        private String date;

        public Get date(String date) { this.date = date; return this; }

        public String getUrl() {
            String path = "/sleep-service/sleep/dailySleep";
            List<String> query = new ArrayList<>();
            addQuery(query, "date", date);
            return url(path, query);
        }

        public DailySleepDTO get() throws Exception {
            return getJson(getUrl(), new TypeToken<DailySleepDTO>() {}.getType());
        }
    }
}
