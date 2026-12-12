package io.github.jeremybcook.client.garmin.model;


public class UserInfoDto {
    private Long   userProfilePk;
    private String displayname;
    private String fullname;
    private String profileImageUrlLarge;
    private String profileImageUrlMedium;
    private String profileImageUrlSmall;

    public Long   getUserProfilePk()         { return userProfilePk;         }
    public String getDisplayname()           { return displayname;           }
    public String getFullname()              { return fullname;              }
    public String getProfileImageUrlLarge()  { return profileImageUrlLarge;  }
    public String getProfileImageUrlMedium() { return profileImageUrlMedium; }
    public String getProfileImageUrlSmall()  { return profileImageUrlSmall;  }
}
