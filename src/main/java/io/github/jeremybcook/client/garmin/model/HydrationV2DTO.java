package io.github.jeremybcook.client.garmin.model;


public class HydrationV2DTO {
    private Integer goalInMl;
    private Double  goalInFractionalMl;
    private Double  consumedInFractionalMl;

    public Integer getGoalInMl()               { return goalInMl;               }
    public Double  getGoalInFractionalMl()     { return goalInFractionalMl;     }
    public Double  getConsumedInFractionalMl() { return consumedInFractionalMl; }
}
