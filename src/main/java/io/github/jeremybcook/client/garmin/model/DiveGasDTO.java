package io.github.jeremybcook.client.garmin.model;


public class DiveGasDTO {
    private Integer heliumContent;
    private Integer oxygenContent;
    private Integer status;
    private Integer gasIndex;
    private Double  volume;
    private UnitDTO volumeUnit;
    private String  tankType;
    private Double  tankStartingPressure;
    private UnitDTO tankStartingPressureUnit;
    private Double  tankEndingPressure;
    private UnitDTO tankEndingPressureUnit;
    private Double  tankSize;
    private UnitDTO tankSizeUnit;
    private Double  sacRate;
    private Integer gasMode;

    public Integer getHeliumContent()            { return heliumContent;            }
    public Integer getOxygenContent()            { return oxygenContent;            }
    public Integer getStatus()                   { return status;                   }
    public Integer getGasIndex()                 { return gasIndex;                 }
    public Double  getVolume()                   { return volume;                   }
    public UnitDTO getVolumeUnit()               { return volumeUnit;               }
    public String  getTankType()                 { return tankType;                 }
    public Double  getTankStartingPressure()     { return tankStartingPressure;     }
    public UnitDTO getTankStartingPressureUnit() { return tankStartingPressureUnit; }
    public Double  getTankEndingPressure()       { return tankEndingPressure;       }
    public UnitDTO getTankEndingPressureUnit()   { return tankEndingPressureUnit;   }
    public Double  getTankSize()                 { return tankSize;                 }
    public UnitDTO getTankSizeUnit()             { return tankSizeUnit;             }
    public Double  getSacRate()                  { return sacRate;                  }
    public Integer getGasMode()                  { return gasMode;                  }
}
