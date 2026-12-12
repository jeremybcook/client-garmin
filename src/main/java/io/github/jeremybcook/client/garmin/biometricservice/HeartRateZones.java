package io.github.jeremybcook.client.garmin.biometricservice;

import io.github.jeremybcook.client.garmin.Rest;

import java.util.ArrayList;
import java.util.List;
import com.google.gson.reflect.TypeToken;
import io.github.jeremybcook.client.garmin.model.*;

public class HeartRateZones {
    public static class Get extends Rest.Builder<Get> {
        private Boolean generateDefaults;

        public Get generateDefaults(Boolean generateDefaults) { this.generateDefaults = generateDefaults; return this; }

        public String getUrl() {
            String path = "/biometric-service/heartRateZones/v2";
            List<String> query = new ArrayList<>();
            addQuery(query, "generateDefaults", generateDefaults);
            return url(path, query);
        }

        public List<HeartRateZonesDTO> get() throws Exception {
            return getJson(getUrl(), new TypeToken<List<HeartRateZonesDTO>>() {}.getType());
        }
    }
}
