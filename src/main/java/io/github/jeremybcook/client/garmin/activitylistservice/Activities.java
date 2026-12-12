package io.github.jeremybcook.client.garmin.activitylistservice;

import io.github.jeremybcook.client.garmin.Rest;

import java.util.ArrayList;
import java.util.List;
import com.google.gson.reflect.TypeToken;
import io.github.jeremybcook.client.garmin.model.*;

public class Activities {
    public static class Get extends Rest.Builder<Get> {
        private Integer start;
        private Integer limit;
        private Integer favorite;
        private String sortOrder;
        private Boolean excludeChildren;
        private String sortBy;
        private String search;
        private String activityType;
        private String activitySubType;
        private String eventType;
        private Long minDistance;
        private Long maxDistance;
        private Long minDuration;
        private Long maxDuration;
        private Long minElevation;
        private Long maxElevation;
        private String startDate;
        private String endDate;
        private Double upperLatitude;
        private Double rightLongitude;
        private Double lowerLatitude;
        private Double leftLongitude;
        private Long lowerMaxDepth;
        private Long upperMaxDepth;
        private Boolean decoDive;
        private Long minElapsedDuration;
        private Long maxElapsedDuration;
        private Long minBottomTime;
        private Long maxBottomTime;
        private Long minAvgPower;
        private List<String> excludedActivitySubType;
        private List<String> requiredField;

        public Get start(Integer start) { this.start = start; return this; }
        public Get limit(Integer limit) { this.limit = limit; return this; }
        public Get favorite(Integer favorite) { this.favorite = favorite; return this; }
        public Get sortOrder(String sortOrder) { this.sortOrder = sortOrder; return this; }
        public Get excludeChildren(Boolean excludeChildren) { this.excludeChildren = excludeChildren; return this; }
        public Get sortBy(String sortBy) { this.sortBy = sortBy; return this; }
        public Get search(String search) { this.search = search; return this; }
        public Get activityType(String activityType) { this.activityType = activityType; return this; }
        public Get activitySubType(String activitySubType) { this.activitySubType = activitySubType; return this; }
        public Get eventType(String eventType) { this.eventType = eventType; return this; }
        public Get minDistance(Long minDistance) { this.minDistance = minDistance; return this; }
        public Get maxDistance(Long maxDistance) { this.maxDistance = maxDistance; return this; }
        public Get minDuration(Long minDuration) { this.minDuration = minDuration; return this; }
        public Get maxDuration(Long maxDuration) { this.maxDuration = maxDuration; return this; }
        public Get minElevation(Long minElevation) { this.minElevation = minElevation; return this; }
        public Get maxElevation(Long maxElevation) { this.maxElevation = maxElevation; return this; }
        public Get startDate(String startDate) { this.startDate = startDate; return this; }
        public Get endDate(String endDate) { this.endDate = endDate; return this; }
        public Get upperLatitude(Double upperLatitude) { this.upperLatitude = upperLatitude; return this; }
        public Get rightLongitude(Double rightLongitude) { this.rightLongitude = rightLongitude; return this; }
        public Get lowerLatitude(Double lowerLatitude) { this.lowerLatitude = lowerLatitude; return this; }
        public Get leftLongitude(Double leftLongitude) { this.leftLongitude = leftLongitude; return this; }
        public Get lowerMaxDepth(Long lowerMaxDepth) { this.lowerMaxDepth = lowerMaxDepth; return this; }
        public Get upperMaxDepth(Long upperMaxDepth) { this.upperMaxDepth = upperMaxDepth; return this; }
        public Get decoDive(Boolean decoDive) { this.decoDive = decoDive; return this; }
        public Get minElapsedDuration(Long minElapsedDuration) { this.minElapsedDuration = minElapsedDuration; return this; }
        public Get maxElapsedDuration(Long maxElapsedDuration) { this.maxElapsedDuration = maxElapsedDuration; return this; }
        public Get minBottomTime(Long minBottomTime) { this.minBottomTime = minBottomTime; return this; }
        public Get maxBottomTime(Long maxBottomTime) { this.maxBottomTime = maxBottomTime; return this; }
        public Get minAvgPower(Long minAvgPower) { this.minAvgPower = minAvgPower; return this; }
        public Get excludedActivitySubType(List<String> excludedActivitySubType) { this.excludedActivitySubType = excludedActivitySubType; return this; }
        public Get requiredField(List<String> requiredField) { this.requiredField = requiredField; return this; }

        public String getUrl() {
            String path = "/activitylist-service/activities/search/activities";
            List<String> query = new ArrayList<>();
            addQuery(query, "start", start);
            addQuery(query, "limit", limit);
            addQuery(query, "favorite", favorite);
            addQuery(query, "sortOrder", sortOrder);
            addQuery(query, "excludeChildren", excludeChildren);
            addQuery(query, "sortBy", sortBy);
            addQuery(query, "search", search);
            addQuery(query, "activityType", activityType);
            addQuery(query, "activitySubType", activitySubType);
            addQuery(query, "eventType", eventType);
            addQuery(query, "minDistance", minDistance);
            addQuery(query, "maxDistance", maxDistance);
            addQuery(query, "minDuration", minDuration);
            addQuery(query, "maxDuration", maxDuration);
            addQuery(query, "minElevation", minElevation);
            addQuery(query, "maxElevation", maxElevation);
            addQuery(query, "startDate", startDate);
            addQuery(query, "endDate", endDate);
            addQuery(query, "upperLatitude", upperLatitude);
            addQuery(query, "rightLongitude", rightLongitude);
            addQuery(query, "lowerLatitude", lowerLatitude);
            addQuery(query, "leftLongitude", leftLongitude);
            addQuery(query, "lowerMaxDepth", lowerMaxDepth);
            addQuery(query, "upperMaxDepth", upperMaxDepth);
            addQuery(query, "decoDive", decoDive);
            addQuery(query, "minElapsedDuration", minElapsedDuration);
            addQuery(query, "maxElapsedDuration", maxElapsedDuration);
            addQuery(query, "minBottomTime", minBottomTime);
            addQuery(query, "maxBottomTime", maxBottomTime);
            addQuery(query, "minAvgPower", minAvgPower);
            addQuery(query, "excludedActivitySubType", excludedActivitySubType);
            addQuery(query, "requiredField", requiredField);
            return url(path, query);
        }

        public List<SummarizedActivityDTO> get() throws Exception {
            return getJson(getUrl(), new TypeToken<List<SummarizedActivityDTO>>() {}.getType());
        }
    }
}
