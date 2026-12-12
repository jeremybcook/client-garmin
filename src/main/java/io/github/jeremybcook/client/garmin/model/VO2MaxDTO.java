package io.github.jeremybcook.client.garmin.model;


public class VO2MaxDTO {
    private String calendarDate;
    private Double vo2MaxPreciseValue;
    private Double vo2MaxValue;

    public String getCalendarDate()       { return calendarDate;       }
    public Double getVo2MaxPreciseValue() { return vo2MaxPreciseValue; }
    public Double getVo2MaxValue()        { return vo2MaxValue;        }
}
