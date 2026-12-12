package io.github.jeremybcook.client.garmin.model;


public class ActivityTypeDTO {
    private Long   typeId;
    private String typeKey;
    private Long   parentTypeId;

    public Long   getTypeId()       { return typeId;       }
    public String getTypeKey()      { return typeKey;      }
    public Long   getParentTypeId() { return parentTypeId; }
}
