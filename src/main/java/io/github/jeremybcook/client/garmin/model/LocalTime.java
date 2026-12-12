package io.github.jeremybcook.client.garmin.model;


public class LocalTime {
    private Integer hour;
    private Integer minute;
    private Integer nano;
    private Integer second;

    public Integer getHour()   { return hour;   }
    public Integer getMinute() { return minute; }
    public Integer getNano()   { return nano;   }
    public Integer getSecond() { return second; }
}
