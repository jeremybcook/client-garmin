package io.github.jeremybcook.client.garmin.downloadservice;

import io.github.jeremybcook.client.garmin.Rest;

public class ActivityFile {
    public static class Get extends Rest.Builder<Get> {
        private Long activityId;

        public Get activityId(Long activityId) { this.activityId = activityId; return this; }

        public String getUrl() {
            String path = "/download-service/files/activity/" + path("activityId", activityId) + "";
            return url(path, java.util.Collections.emptyList());
        }

        public byte[] get() throws Exception {
            return getBytes(getUrl());
        }
    }
}
