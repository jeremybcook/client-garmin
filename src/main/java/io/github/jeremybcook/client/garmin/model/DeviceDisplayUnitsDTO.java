package io.github.jeremybcook.client.garmin.model;


public class DeviceDisplayUnitsDTO {
    private String distanceDisplayMeasure;
    private String elevationDisplayMeasure;
    private String speedDisplayMeasure;
    private String verticalSpeedDisplayMeasure;

    public String getDistanceDisplayMeasure()      { return distanceDisplayMeasure;      }
    public String getElevationDisplayMeasure()     { return elevationDisplayMeasure;     }
    public String getSpeedDisplayMeasure()         { return speedDisplayMeasure;         }
    public String getVerticalSpeedDisplayMeasure() { return verticalSpeedDisplayMeasure; }
}
