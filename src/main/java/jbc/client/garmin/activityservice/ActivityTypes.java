package jbc.client.garmin.activityservice;

import jbc.client.garmin.Rest;

import java.util.List;
import com.google.gson.reflect.TypeToken;
import jbc.client.garmin.model.*;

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
