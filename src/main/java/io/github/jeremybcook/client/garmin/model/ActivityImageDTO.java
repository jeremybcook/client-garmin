package io.github.jeremybcook.client.garmin.model;


public class ActivityImageDTO {
    private String url;
    private String smallUrl;
    private String mediumUrl;
    private Long   expirationTimestamp;

    public String getUrl()                 { return url;                 }
    public String getSmallUrl()            { return smallUrl;            }
    public String getMediumUrl()           { return mediumUrl;           }
    public Long   getExpirationTimestamp() { return expirationTimestamp; }
}
