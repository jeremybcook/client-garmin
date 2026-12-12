package io.github.jeremybcook.client.garmin.userprofileservice;

import io.github.jeremybcook.client.garmin.Rest;

import java.util.List;
import com.google.gson.reflect.TypeToken;
import io.github.jeremybcook.client.garmin.model.*;

public class UserSettings {
    public static class Get extends Rest.Builder<Get> {


        public String getUrl() {
            String path = "/userprofile-service/userprofile/settings";
            return url(path, java.util.Collections.emptyList());
        }

        public UserSettingsDTO get() throws Exception {
            return getJson(getUrl(), new TypeToken<UserSettingsDTO>() {}.getType());
        }
    }
}
