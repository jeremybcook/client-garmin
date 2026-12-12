package io.github.jeremybcook.client.garmin.model;

import com.google.gson.JsonObject;

public class MultiValueWellnessChartItemDTO {
    private String     calendarDate;
    private JsonObject values;

    public String     getCalendarDate() { return calendarDate; }
    public JsonObject getValues()       { return values;       }
}
