package io.github.jeremybcook.client.garmin.model;


public class WeightAverageDTO {
    private Double  from;
    private Double  until;
    private Double  weight;
    private Double  bmi;
    private Double  bodyFat;
    private Double  bodyWater;
    private Integer boneMass;
    private Integer muscleMass;
    private Integer physiqueRating;
    private Integer visceralFat;
    private Double  metabolicAge;

    public Double  getFrom()           { return from;           }
    public Double  getUntil()          { return until;          }
    public Double  getWeight()         { return weight;         }
    public Double  getBmi()            { return bmi;            }
    public Double  getBodyFat()        { return bodyFat;        }
    public Double  getBodyWater()      { return bodyWater;      }
    public Integer getBoneMass()       { return boneMass;       }
    public Integer getMuscleMass()     { return muscleMass;     }
    public Integer getPhysiqueRating() { return physiqueRating; }
    public Integer getVisceralFat()    { return visceralFat;    }
    public Double  getMetabolicAge()   { return metabolicAge;   }
}
