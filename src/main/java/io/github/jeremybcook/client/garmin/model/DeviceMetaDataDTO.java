package io.github.jeremybcook.client.garmin.model;


public class DeviceMetaDataDTO {
    private Long   deviceId;
    private Long   deviceTypeId;
    private Long   deviceVersionId;
    private String deviceVersion;
    private String deviceName;

    public Long   getDeviceId()        { return deviceId;        }
    public Long   getDeviceTypeId()    { return deviceTypeId;    }
    public Long   getDeviceVersionId() { return deviceVersionId; }
    public String getDeviceVersion()   { return deviceVersion;   }
    public String getDeviceName()      { return deviceName;      }
}
