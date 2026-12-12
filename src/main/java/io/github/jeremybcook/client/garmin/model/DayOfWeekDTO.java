package io.github.jeremybcook.client.garmin.model;


public class DayOfWeekDTO {
    private Integer dayId;
    private String  dayName;
    private Integer sortOrder;
    private Boolean isPossibleFirstDay;

    public Integer getDayId()              { return dayId;              }
    public String  getDayName()            { return dayName;            }
    public Integer getSortOrder()          { return sortOrder;          }
    public Boolean getIsPossibleFirstDay() { return isPossibleFirstDay; }
}
