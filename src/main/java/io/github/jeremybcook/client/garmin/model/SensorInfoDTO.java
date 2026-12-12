package io.github.jeremybcook.client.garmin.model;


public class SensorInfoDTO {
    private String  manufacturer;
    private Long    serialNumber;
    private String  sku;
    private Integer fitProductNumber;
    private String  sourceType;
    private String  antplusDeviceType;
    private String  localDeviceType;
    private String  bodyLocation;
    private Double  softwareVersion;
    private String  batteryStatus;
    private String  bleDeviceType;
    private String  productName;
    private Integer batteryLevel;

    public String  getManufacturer()      { return manufacturer;      }
    public Long    getSerialNumber()      { return serialNumber;      }
    public String  getSku()               { return sku;               }
    public Integer getFitProductNumber()  { return fitProductNumber;  }
    public String  getSourceType()        { return sourceType;        }
    public String  getAntplusDeviceType() { return antplusDeviceType; }
    public String  getLocalDeviceType()   { return localDeviceType;   }
    public String  getBodyLocation()      { return bodyLocation;      }
    public Double  getSoftwareVersion()   { return softwareVersion;   }
    public String  getBatteryStatus()     { return batteryStatus;     }
    public String  getBleDeviceType()     { return bleDeviceType;     }
    public String  getProductName()       { return productName;       }
    public Integer getBatteryLevel()      { return batteryLevel;      }
}
