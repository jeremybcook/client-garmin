package io.github.jeremybcook.client.garmin.model;


public class HrvSummaryDTO {
    private String           calendarDate;
    private Integer          weeklyAvg;
    private Integer          lastNightAvg;
    private Integer          lastNight5MinHigh;
    private BaselineScoreDTO baseline;
    private String           status;
    private String           feedbackPhrase;
    private String           createTimeStamp;

    public String           getCalendarDate()      { return calendarDate;      }
    public Integer          getWeeklyAvg()         { return weeklyAvg;         }
    public Integer          getLastNightAvg()      { return lastNightAvg;      }
    public Integer          getLastNight5MinHigh() { return lastNight5MinHigh; }
    public BaselineScoreDTO getBaseline()          { return baseline;          }
    public String           getStatus()            { return status;            }
    public String           getFeedbackPhrase()    { return feedbackPhrase;    }
    public String           getCreateTimeStamp()   { return createTimeStamp;   }
}
