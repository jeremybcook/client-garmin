package jbc.client.garmin.usersummaryservice;

import jbc.client.garmin.Rest;

import java.util.ArrayList;
import java.util.List;
import com.google.gson.reflect.TypeToken;
import jbc.client.garmin.model.*;

public class DailySummaries {
    public static class Get extends Rest.Builder<Get> {
        private String startDate;
        private String endDate;

        public Get startDate(String startDate) { this.startDate = startDate; return this; }
        public Get endDate(String endDate) { this.endDate = endDate; return this; }

        public String getUrl() {
            String path = "/usersummary-service/v2/dailysummaries";
            List<String> query = new ArrayList<>();
            addQuery(query, "startDate", startDate);
            addQuery(query, "endDate", endDate);
            return url(path, query);
        }

        public ApiDocumentListUserDailySummaryV2DTO get() throws Exception {
            return getJson(getUrl(), new TypeToken<ApiDocumentListUserDailySummaryV2DTO>() {}.getType());
        }
    }
}
