package io.github.jeremybcook.client.garmin.model;

import java.util.List;

public class ActivitySummaryDTO {
    private Long                  activityId;
    private UUID                  activityUUID;
    private String                activityName;
    private String                description;
    private Long                  userProfileId;
    private Long                  parentId;
    private String                parentName;
    private Boolean               isMultiSportParent;
    private ActivityTypeDTO       activityTypeDTO;
    private EventTypeDTO          eventTypeDTO;
    private AccessControlRuleDTO  accessControlRuleDTO;
    private TimeZoneUnitDTO       timeZoneUnitDTO;
    private MetadataDTO           metadataDTO;
    private SummaryDTO            summaryDTO;
    private String                locationName;
    private DiveInfoDTO           diveInfo;
    private List<SplitSummaryDTO> splitSummaries;
    private VideoGameInfoDTO      videoGameInfo;
    private DeviceDisplayUnitsDTO deviceDisplayUnitsDTO;

    public Long                  getActivityId()            { return activityId;            }
    public UUID                  getActivityUUID()          { return activityUUID;          }
    public String                getActivityName()          { return activityName;          }
    public String                getDescription()           { return description;           }
    public Long                  getUserProfileId()         { return userProfileId;         }
    public Long                  getParentId()              { return parentId;              }
    public String                getParentName()            { return parentName;            }
    public Boolean               getIsMultiSportParent()    { return isMultiSportParent;    }
    public ActivityTypeDTO       getActivityTypeDTO()       { return activityTypeDTO;       }
    public EventTypeDTO          getEventTypeDTO()          { return eventTypeDTO;          }
    public AccessControlRuleDTO  getAccessControlRuleDTO()  { return accessControlRuleDTO;  }
    public TimeZoneUnitDTO       getTimeZoneUnitDTO()       { return timeZoneUnitDTO;       }
    public MetadataDTO           getMetadataDTO()           { return metadataDTO;           }
    public SummaryDTO            getSummaryDTO()            { return summaryDTO;            }
    public String                getLocationName()          { return locationName;          }
    public DiveInfoDTO           getDiveInfo()              { return diveInfo;              }
    public List<SplitSummaryDTO> getSplitSummaries()        { return splitSummaries;        }
    public VideoGameInfoDTO      getVideoGameInfo()         { return videoGameInfo;         }
    public DeviceDisplayUnitsDTO getDeviceDisplayUnitsDTO() { return deviceDisplayUnitsDTO; }
}
