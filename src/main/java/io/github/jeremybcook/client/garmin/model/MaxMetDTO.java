package io.github.jeremybcook.client.garmin.model;


public class MaxMetDTO {
    private VO2MaxDTO generic;
    private VO2MaxDTO cycling;
    private VO2MaxDTO rowing;

    public VO2MaxDTO getGeneric() { return generic; }
    public VO2MaxDTO getCycling() { return cycling; }
    public VO2MaxDTO getRowing()  { return rowing;  }
}
