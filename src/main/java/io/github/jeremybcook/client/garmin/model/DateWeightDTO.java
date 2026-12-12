package io.github.jeremybcook.client.garmin.model;


public class DateWeightDTO {
    private Double  date;
    private String  calendarDate;
    private Double  weight;
    private Double  bmi;
    private Double  bodyFat;
    private Double  bodyWater;
    private Integer boneMass;
    private Integer muscleMass;
    private Integer physiqueRating;
    private Integer visceralFat;
    private Double  metabolicAge;
    private Long    timestampGMT;
    private Double  weightDelta;
    private Long    samplePk;

    public Double  getDate()           { return date;           }
    public String  getCalendarDate()   { return calendarDate;   }
    public Double  getWeight()         { return weight;         }
    public Double  getBmi()            { return bmi;            }
    public Double  getBodyFat()        { return bodyFat;        }
    public Double  getBodyWater()      { return bodyWater;      }
    public Integer getBoneMass()       { return boneMass;       }
    public Integer getMuscleMass()     { return muscleMass;     }
    public Integer getPhysiqueRating() { return physiqueRating; }
    public Integer getVisceralFat()    { return visceralFat;    }
    public Double  getMetabolicAge()   { return metabolicAge;   }
    public Long    getTimestampGMT()   { return timestampGMT;   }
    public Double  getWeightDelta()    { return weightDelta;    }
    public Long    getSamplePk()       { return samplePk;       }
}
