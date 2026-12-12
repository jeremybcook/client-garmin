package io.github.jeremybcook.client.garmin.model;


public class UnitFormatDTO {
    private Long    formatId;
    private String  formatKey;
    private Integer minFraction;
    private Integer maxFraction;
    private Boolean groupingUsed;
    private String  displayFormat;

    public Long    getFormatId()      { return formatId;      }
    public String  getFormatKey()     { return formatKey;     }
    public Integer getMinFraction()   { return minFraction;   }
    public Integer getMaxFraction()   { return maxFraction;   }
    public Boolean getGroupingUsed()  { return groupingUsed;  }
    public String  getDisplayFormat() { return displayFormat; }
}
