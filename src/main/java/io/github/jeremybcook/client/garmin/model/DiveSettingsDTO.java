package io.github.jeremybcook.client.garmin.model;


public class DiveSettingsDTO {
    private String  name;
    private Integer model;
    private Integer gfLow;
    private Integer gfHigh;
    private Integer waterType;
    private Double  waterDensity;
    private Integer ccrLowSetpointSwitchMode;
    private Double  ccrLowSetpoint;
    private Double  ccrLowSetpointDepth;
    private Integer ccrHighSetpointSwitchMode;
    private Double  ccrHighSetpoint;
    private Double  ccrHighSetpointDepth;

    public String  getName()                      { return name;                      }
    public Integer getModel()                     { return model;                     }
    public Integer getGfLow()                     { return gfLow;                     }
    public Integer getGfHigh()                    { return gfHigh;                    }
    public Integer getWaterType()                 { return waterType;                 }
    public Double  getWaterDensity()              { return waterDensity;              }
    public Integer getCcrLowSetpointSwitchMode()  { return ccrLowSetpointSwitchMode;  }
    public Double  getCcrLowSetpoint()            { return ccrLowSetpoint;            }
    public Double  getCcrLowSetpointDepth()       { return ccrLowSetpointDepth;       }
    public Integer getCcrHighSetpointSwitchMode() { return ccrHighSetpointSwitchMode; }
    public Double  getCcrHighSetpoint()           { return ccrHighSetpoint;           }
    public Double  getCcrHighSetpointDepth()      { return ccrHighSetpointDepth;      }
}
