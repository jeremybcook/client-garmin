package io.github.jeremybcook.client.garmin.model;

import java.util.List;

public class ActivityCommentDTO {
    private String            conversationCommentUuid;
    private Long              conversationCommentPk;
    private String            conversationUuid;
    private Long              activityCommentPk;
    private Long              authorSocProfilePk;
    private String            authorDisplayName;
    private String            authorFullName;
    private Long              authorUserProfilePk;
    private String            authorImageUrl;
    private String            body;
    private Long              activityId;
    private Integer           activityCommentLikeCount;
    private Boolean           requestorCanEdit;
    private Boolean           requestorCanDelete;
    private Boolean           authorPro;
    private String            createDate;
    private String            lastUpdatedDate;
    private Boolean           activityCommentLikedByUser;
    private List<String>      activityCommentLikeDisplayNames;
    private List<String>      activityCommentLikeFullNames;
    private Long              groupPk;
    private List<UserInfoDto> activityCommentLikeAuthors;

    public String            getConversationCommentUuid()         { return conversationCommentUuid;         }
    public Long              getConversationCommentPk()           { return conversationCommentPk;           }
    public String            getConversationUuid()                { return conversationUuid;                }
    public Long              getActivityCommentPk()               { return activityCommentPk;               }
    public Long              getAuthorSocProfilePk()              { return authorSocProfilePk;              }
    public String            getAuthorDisplayName()               { return authorDisplayName;               }
    public String            getAuthorFullName()                  { return authorFullName;                  }
    public Long              getAuthorUserProfilePk()             { return authorUserProfilePk;             }
    public String            getAuthorImageUrl()                  { return authorImageUrl;                  }
    public String            getBody()                            { return body;                            }
    public Long              getActivityId()                      { return activityId;                      }
    public Integer           getActivityCommentLikeCount()        { return activityCommentLikeCount;        }
    public Boolean           getRequestorCanEdit()                { return requestorCanEdit;                }
    public Boolean           getRequestorCanDelete()              { return requestorCanDelete;              }
    public Boolean           getAuthorPro()                       { return authorPro;                       }
    public String            getCreateDate()                      { return createDate;                      }
    public String            getLastUpdatedDate()                 { return lastUpdatedDate;                 }
    public Boolean           getActivityCommentLikedByUser()      { return activityCommentLikedByUser;      }
    public List<String>      getActivityCommentLikeDisplayNames() { return activityCommentLikeDisplayNames; }
    public List<String>      getActivityCommentLikeFullNames()    { return activityCommentLikeFullNames;    }
    public Long              getGroupPk()                         { return groupPk;                         }
    public List<UserInfoDto> getActivityCommentLikeAuthors()      { return activityCommentLikeAuthors;      }
}
