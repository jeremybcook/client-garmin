package io.github.jeremybcook.client.garmin.model;


public class HrvReadingDTO {
    private Integer hrvValue;
    private String  readingTimeGMT;
    private String  readingTimeLocal;

    public Integer getHrvValue()         { return hrvValue;         }
    public String  getReadingTimeGMT()   { return readingTimeGMT;   }
    public String  getReadingTimeLocal() { return readingTimeLocal; }
}
