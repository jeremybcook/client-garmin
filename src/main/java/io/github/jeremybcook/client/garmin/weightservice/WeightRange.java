package io.github.jeremybcook.client.garmin.weightservice;

import io.github.jeremybcook.client.garmin.Rest;

import java.util.ArrayList;
import java.util.List;
import com.google.gson.reflect.TypeToken;
import io.github.jeremybcook.client.garmin.model.*;

public class WeightRange {
    public static class Get extends Rest.Builder<Get> {
        private String startDate;
        private String endDate;
        private Boolean includeAll;

        public Get startDate(String startDate) { this.startDate = startDate; return this; }
        public Get endDate(String endDate) { this.endDate = endDate; return this; }
        public Get includeAll(Boolean includeAll) { this.includeAll = includeAll; return this; }

        public String getUrl() {
            String path = "/weight-service/weight/range/" + path("startDate", startDate) + "/" + path("endDate", endDate) + "";
            List<String> query = new ArrayList<>();
            addQuery(query, "includeAll", includeAll);
            return url(path, query);
        }

        public WeightRangeDTO get() throws Exception {
            return getJson(getUrl(), new TypeToken<WeightRangeDTO>() {}.getType());
        }
    }
}
