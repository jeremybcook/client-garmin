package io.github.jeremybcook.client.garmin.activityservice;

import io.github.jeremybcook.client.garmin.Rest;

import java.util.List;
import com.google.gson.reflect.TypeToken;
import io.github.jeremybcook.client.garmin.model.*;

public class Activity {
    public static class Get extends Rest.Builder<Get> {
        private Long activityId;

        public Get activityId(Long activityId) { this.activityId = activityId; return this; }

        public String getUrl() {
            String path = "/activity-service/activity/" + path("activityId", activityId) + "";
            return url(path, java.util.Collections.emptyList());
        }

        public ActivitySummaryDTO get() throws Exception {
            return getJson(getUrl(), new TypeToken<ActivitySummaryDTO>() {}.getType());
        }
    }
}
