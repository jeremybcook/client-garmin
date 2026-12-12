package io.github.jeremybcook.client.garmin.model;


public class SummarizedDiveGasDTO {
    private Integer heliumContent;
    private Integer oxygenContent;
    private Integer gasIndex;
    private Integer gasMode;

    public Integer getHeliumContent() { return heliumContent; }
    public Integer getOxygenContent() { return oxygenContent; }
    public Integer getGasIndex()      { return gasIndex;      }
    public Integer getGasMode()       { return gasMode;       }
}
