package io.github.jeremybcook.client.garmin.model;


public class MenstrualCycleAnalysisDTO {
    private CycleTypeAnalysisDTO cycleTypeAnalysis;
    private Boolean              perimenopauseDetected;

    public CycleTypeAnalysisDTO getCycleTypeAnalysis()     { return cycleTypeAnalysis;     }
    public Boolean              getPerimenopauseDetected() { return perimenopauseDetected; }
}
