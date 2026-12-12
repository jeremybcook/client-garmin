package io.github.jeremybcook.client.garmin.activityservice;

import io.github.jeremybcook.client.garmin.Rest;

import java.util.List;
import com.google.gson.reflect.TypeToken;
import io.github.jeremybcook.client.garmin.model.*;

public class ActivityTypes {
    public static class Get extends Rest.Builder<Get> {


        public String getUrl() {
            String path = "/activity-service/activity/activityTypes/simple";
            return url(path, java.util.Collections.emptyList());
        }

        public List<SimpleActivityTypeDTO> get() throws Exception {
            return getJson(getUrl(), new TypeToken<List<SimpleActivityTypeDTO>>() {}.getType());
        }
    }
}
