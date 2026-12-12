package io.github.jeremybcook.client.garmin.model;


public class UserDailySummaryV2DTO {
    private String                  uuid;
    private Long                    userProfilePk;
    private String                  calendarDate;
    private String                  source;
    private Boolean                 includesWellnessData;
    private Boolean                 includesActivityData;
    private WellnessChronologyV2DTO wellnessChronology;
    private MovementV2DTO           movement;
    private CaloriesV2DTO           calories;
    private HeartRateV2DTO          heartRate;
    private IntensityMinutesV2DTO   intensityMinutes;
    private StressV2DTO             stress;
    private BodyBatteryV2DTO        bodyBattery;
    private HydrationV2DTO          hydration;
    private RespirationV2DTO        respiration;
    private PulseOxV2DTO            pulseOx;
    private JetLagV2DTO             jetLag;

    public String                  getUuid()                 { return uuid;                 }
    public Long                    getUserProfilePk()        { return userProfilePk;        }
    public String                  getCalendarDate()         { return calendarDate;         }
    public String                  getSource()               { return source;               }
    public Boolean                 getIncludesWellnessData() { return includesWellnessData; }
    public Boolean                 getIncludesActivityData() { return includesActivityData; }
    public WellnessChronologyV2DTO getWellnessChronology()   { return wellnessChronology;   }
    public MovementV2DTO           getMovement()             { return movement;             }
    public CaloriesV2DTO           getCalories()             { return calories;             }
    public HeartRateV2DTO          getHeartRate()            { return heartRate;            }
    public IntensityMinutesV2DTO   getIntensityMinutes()     { return intensityMinutes;     }
    public StressV2DTO             getStress()               { return stress;               }
    public BodyBatteryV2DTO        getBodyBattery()          { return bodyBattery;          }
    public HydrationV2DTO          getHydration()            { return hydration;            }
    public RespirationV2DTO        getRespiration()          { return respiration;          }
    public PulseOxV2DTO            getPulseOx()              { return pulseOx;              }
    public JetLagV2DTO             getJetLag()               { return jetLag;               }
}
