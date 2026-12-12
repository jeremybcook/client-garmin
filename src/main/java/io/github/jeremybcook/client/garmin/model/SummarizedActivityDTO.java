package io.github.jeremybcook.client.garmin.model;

import java.util.List;

public class SummarizedActivityDTO {
    private Long                         activityId;
    private String                       activityName;
    private String                       description;
    private String                       startTimeLocal;
    private String                       startTimeGMT;
    private ActivityTypeDTO              activityType;
    private EventTypeDTO                 eventType;
    private List<ActivityCommentDTO>     comments;
    private Boolean                      isFavorite;
    private Boolean                      isPR;
    private Boolean                      isAutoCalcCalories;
    private Boolean                      isParent;
    private Long                         parentId;
    private Double                       distance;
    private Double                       duration;
    private Double                       elapsedDuration;
    private Double                       movingDuration;
    private Double                       elevationGain;
    private Double                       elevationLoss;
    private Double                       averageSpeed;
    private Double                       maxSpeed;
    private Double                       startLatitude;
    private Double                       startLongitude;
    private Boolean                      hasPolyline;
    private Boolean                      hasImages;
    private Long                         ownerId;
    private String                       ownerDisplayName;
    private String                       ownerFullName;
    private String                       ownerProfileImageUrlSmall;
    private String                       ownerProfileImageUrlMedium;
    private String                       ownerProfileImageUrlLarge;
    private Double                       calories;
    private Double                       bmrCalories;
    private Double                       averageHR;
    private Double                       maxHR;
    private Double                       averageRunningCadenceInStepsPerMinute;
    private Double                       maxRunningCadenceInStepsPerMinute;
    private Double                       maxLapAvgRunCadence;
    private Double                       averageBikingCadenceInRevPerMinute;
    private Double                       maxBikingCadenceInRevPerMinute;
    private Double                       averageSwimCadenceInStrokesPerMinute;
    private Double                       maxSwimCadenceInStrokesPerMinute;
    private Double                       averageSwolf;
    private Long                         activeLengths;
    private Long                         steps;
    private Integer                      numberOfActivityLikes;
    private Integer                      numberOfActivityComments;
    private Boolean                      likedByUser;
    private Boolean                      commentedByUser;
    private List<String>                 activityLikeDisplayNames;
    private List<String>                 activityLikeFullNames;
    private List<String>                 activityLikeProfileImageUrls;
    private String                       requestorRelationship;
    private AccessControlRuleDTO         privacy;
    private Double                       poolLength;
    private UnitDTO                      unitOfPoolLength;
    private Boolean                      hasVideo;
    private String                       videoUrl;
    private Long                         beginTimestamp;
    private Integer                      sportTypeId;
    private Double                       avgPower;
    private Double                       maxPower;
    private Double                       aerobicTrainingEffect;
    private Double                       anaerobicTrainingEffect;
    private Double                       strokes;
    private Double                       normPower;
    private Double                       leftBalance;
    private Double                       rightBalance;
    private Double                       avgLeftBalance;
    private Double                       max20MinPower;
    private Double                       avgVerticalOscillation;
    private Double                       avgGroundContactTime;
    private Double                       avgStrideLength;
    private Double                       avgFractionalCadence;
    private Double                       maxFractionalCadence;
    private Double                       trainingStressScore;
    private Double                       intensityFactor;
    private Double                       vO2MaxValue;
    private Double                       avgVerticalRatio;
    private Double                       avgGroundContactBalance;
    private Double                       lactateThresholdBpm;
    private Double                       getlactateThresholdSpeed;
    private Double                       maxFtp;
    private Double                       avgStrokeDistance;
    private Double                       avgStrokeCadence;
    private Double                       maxStrokeCadence;
    private Double                       avgStrokes;
    private Double                       minStrokes;
    private Double                       minTemperature;
    private Double                       maxTemperature;
    private Double                       minElevation;
    private Double                       maxElevation;
    private Double                       avgElevation;
    private Double                       avgDoubleCadence;
    private Double                       maxDoubleCadence;
    private Boolean                      isElevationCorrected;
    private List<SummarizedExerciseSet>  summarizedExerciseSets;
    private Double                       maxDepth;
    private Double                       avgDepth;
    private Double                       surfaceInterval;
    private Double                       startN2;
    private Double                       endN2;
    private Double                       startCns;
    private Double                       endCns;
    private Boolean                      isDecoDive;
    private SummarizedDiveInfoDTO        summarizedDiveInfo;
    private Integer                      diveCount;
    private List<UserInfoDto>            activityLikeAuthors;
    private Double                       avgVerticalSpeed;
    private Double                       maxVerticalSpeed;
    private Double                       floorsClimbed;
    private Double                       floorsDescended;
    private String                       manufacturer;
    private Long                         diveNumber;
    private String                       locationName;
    private Double                       bottomTime;
    private Integer                      lapCount;
    private Double                       endLatitude;
    private Double                       endLongitude;
    private Double                       flow;
    private Double                       grit;
    private Integer                      jumpCount;
    private Double                       caloriesEstimated;
    private Double                       caloriesConsumed;
    private Double                       waterEstimated;
    private Double                       waterConsumed;
    private Integer                      maxAvgPower_1;
    private Integer                      maxAvgPower_2;
    private Integer                      maxAvgPower_5;
    private Integer                      maxAvgPower_10;
    private Integer                      maxAvgPower_20;
    private Integer                      maxAvgPower_30;
    private Integer                      maxAvgPower_60;
    private Integer                      maxAvgPower_120;
    private Integer                      maxAvgPower_300;
    private Integer                      maxAvgPower_600;
    private Integer                      maxAvgPower_1200;
    private Integer                      maxAvgPower_1800;
    private Integer                      maxAvgPower_3600;
    private Integer                      maxAvgPower_7200;
    private Integer                      maxAvgPower_18000;
    private Boolean                      excludeFromPowerCurveReports;
    private Integer                      totalSets;
    private Integer                      activeSets;
    private Integer                      totalReps;
    private Double                       minRespirationRate;
    private Double                       maxRespirationRate;
    private Double                       avgRespirationRate;
    private String                       trainingEffectLabel;
    private Double                       activityTrainingLoad;
    private Double                       avgFlow;
    private Double                       avgGrit;
    private Double                       minActivityLapDuration;
    private Double                       avgStress;
    private Double                       startStress;
    private Double                       endStress;
    private Double                       differenceStress;
    private Double                       maxStress;
    private String                       aerobicTrainingEffectMessage;
    private String                       anaerobicTrainingEffectMessage;
    private List<MinimalSplitSummaryDTO> splitSummaries;
    private Boolean                      isManualActivity;
    private Integer                      moderateIntensityMinutes;
    private Integer                      vigorousIntensityMinutes;
    private Double                       maxBottomTime;
    private Boolean                      hasSeedFirstbeatProfile;
    private Double                       avgGradeAdjustedSpeed;
    private Double                       avgWheelchairCadence;
    private Double                       maxWheelchairCadence;
    private Double                       avgJumpRopeCadence;
    private Double                       maxJumpRopeCadence;
    private String                       gameName;
    private Integer                      differenceBodyBattery;
    private String                       gameType;
    private Double                       beginPackWeight;
    private Double                       fastestSplit_1000;
    private Double                       fastestSplit_1609;
    private Double                       fastestSplit_5000;
    private Double                       fastestSplit_10000;
    private Double                       fastestSplit_21098;
    private Double                       fastestSplit_42195;
    private Double                       fastestSplit_40000;
    private Double                       fastestSplit_100;
    private Double                       fastestSplit_400;
    private Double                       fastestSplit_750;
    private Double                       fastestSplit_1500;
    private Double                       fastestSplit_91;
    private Double                       fastestSplit_457;
    private Double                       fastestSplit_914;
    private Double                       fastestSplit_1508;
    private Double                       impactLoad;
    private Double                       avgStepSpeedLoss;
    private Double                       avgStepSpeedLossPercent;
    private Double                       hrTimeInZone_1;
    private Double                       hrTimeInZone_2;
    private Double                       hrTimeInZone_3;
    private Double                       hrTimeInZone_4;
    private Double                       hrTimeInZone_5;
    private Double                       powerTimeInZone_1;
    private Double                       powerTimeInZone_2;
    private Double                       powerTimeInZone_3;
    private Double                       powerTimeInZone_4;
    private Double                       powerTimeInZone_5;
    private Double                       powerTimeInZone_6;
    private Double                       powerTimeInZone_7;
    private Double                       longestPoolApneaInterval;
    private Double                       avgForce;
    private Double                       maxForce;
    private Double                       normalizedForce;
    private Double                       poolApneaBreathHoldDuration;
    private DeviceDisplayUnitsDTO        deviceDisplayUnitsDTO;
    private String                       endTimeGMT;
    private Boolean                      qualifyingDive;
    private List<String>                 multiDayActivityUUIDs;
    private String                       activityUUID;
    private Double                       carbonOffset;
    private Integer                      packWeightCalories;
    private Double                       standingTime;
    private Double                       seatedTime;
    private Double                       maxStandingPower;
    private Double                       maxSeatedPower;
    private Double                       avgStandingPower;
    private Double                       avgSeatedPower;
    private Boolean                      parent;
    private Boolean                      decoDive;
    private Boolean                      elevationCorrected;
    private Boolean                      pr;
    private Boolean                      manualActivity;
    private Boolean                      favorite;
    private Boolean                      autoCalcCalories;

    public Long                         getActivityId()                            { return activityId;                            }
    public String                       getActivityName()                          { return activityName;                          }
    public String                       getDescription()                           { return description;                           }
    public String                       getStartTimeLocal()                        { return startTimeLocal;                        }
    public String                       getStartTimeGMT()                          { return startTimeGMT;                          }
    public ActivityTypeDTO              getActivityType()                          { return activityType;                          }
    public EventTypeDTO                 getEventType()                             { return eventType;                             }
    public List<ActivityCommentDTO>     getComments()                              { return comments;                              }
    public Boolean                      getIsFavorite()                            { return isFavorite;                            }
    public Boolean                      getIsPR()                                  { return isPR;                                  }
    public Boolean                      getIsAutoCalcCalories()                    { return isAutoCalcCalories;                    }
    public Boolean                      getIsParent()                              { return isParent;                              }
    public Long                         getParentId()                              { return parentId;                              }
    public Double                       getDistance()                              { return distance;                              }
    public Double                       getDuration()                              { return duration;                              }
    public Double                       getElapsedDuration()                       { return elapsedDuration;                       }
    public Double                       getMovingDuration()                        { return movingDuration;                        }
    public Double                       getElevationGain()                         { return elevationGain;                         }
    public Double                       getElevationLoss()                         { return elevationLoss;                         }
    public Double                       getAverageSpeed()                          { return averageSpeed;                          }
    public Double                       getMaxSpeed()                              { return maxSpeed;                              }
    public Double                       getStartLatitude()                         { return startLatitude;                         }
    public Double                       getStartLongitude()                        { return startLongitude;                        }
    public Boolean                      getHasPolyline()                           { return hasPolyline;                           }
    public Boolean                      getHasImages()                             { return hasImages;                             }
    public Long                         getOwnerId()                               { return ownerId;                               }
    public String                       getOwnerDisplayName()                      { return ownerDisplayName;                      }
    public String                       getOwnerFullName()                         { return ownerFullName;                         }
    public String                       getOwnerProfileImageUrlSmall()             { return ownerProfileImageUrlSmall;             }
    public String                       getOwnerProfileImageUrlMedium()            { return ownerProfileImageUrlMedium;            }
    public String                       getOwnerProfileImageUrlLarge()             { return ownerProfileImageUrlLarge;             }
    public Double                       getCalories()                              { return calories;                              }
    public Double                       getBmrCalories()                           { return bmrCalories;                           }
    public Double                       getAverageHR()                             { return averageHR;                             }
    public Double                       getMaxHR()                                 { return maxHR;                                 }
    public Double                       getAverageRunningCadenceInStepsPerMinute() { return averageRunningCadenceInStepsPerMinute; }
    public Double                       getMaxRunningCadenceInStepsPerMinute()     { return maxRunningCadenceInStepsPerMinute;     }
    public Double                       getMaxLapAvgRunCadence()                   { return maxLapAvgRunCadence;                   }
    public Double                       getAverageBikingCadenceInRevPerMinute()    { return averageBikingCadenceInRevPerMinute;    }
    public Double                       getMaxBikingCadenceInRevPerMinute()        { return maxBikingCadenceInRevPerMinute;        }
    public Double                       getAverageSwimCadenceInStrokesPerMinute()  { return averageSwimCadenceInStrokesPerMinute;  }
    public Double                       getMaxSwimCadenceInStrokesPerMinute()      { return maxSwimCadenceInStrokesPerMinute;      }
    public Double                       getAverageSwolf()                          { return averageSwolf;                          }
    public Long                         getActiveLengths()                         { return activeLengths;                         }
    public Long                         getSteps()                                 { return steps;                                 }
    public Integer                      getNumberOfActivityLikes()                 { return numberOfActivityLikes;                 }
    public Integer                      getNumberOfActivityComments()              { return numberOfActivityComments;              }
    public Boolean                      getLikedByUser()                           { return likedByUser;                           }
    public Boolean                      getCommentedByUser()                       { return commentedByUser;                       }
    public List<String>                 getActivityLikeDisplayNames()              { return activityLikeDisplayNames;              }
    public List<String>                 getActivityLikeFullNames()                 { return activityLikeFullNames;                 }
    public List<String>                 getActivityLikeProfileImageUrls()          { return activityLikeProfileImageUrls;          }
    public String                       getRequestorRelationship()                 { return requestorRelationship;                 }
    public AccessControlRuleDTO         getPrivacy()                               { return privacy;                               }
    public Double                       getPoolLength()                            { return poolLength;                            }
    public UnitDTO                      getUnitOfPoolLength()                      { return unitOfPoolLength;                      }
    public Boolean                      getHasVideo()                              { return hasVideo;                              }
    public String                       getVideoUrl()                              { return videoUrl;                              }
    public Long                         getBeginTimestamp()                        { return beginTimestamp;                        }
    public Integer                      getSportTypeId()                           { return sportTypeId;                           }
    public Double                       getAvgPower()                              { return avgPower;                              }
    public Double                       getMaxPower()                              { return maxPower;                              }
    public Double                       getAerobicTrainingEffect()                 { return aerobicTrainingEffect;                 }
    public Double                       getAnaerobicTrainingEffect()               { return anaerobicTrainingEffect;               }
    public Double                       getStrokes()                               { return strokes;                               }
    public Double                       getNormPower()                             { return normPower;                             }
    public Double                       getLeftBalance()                           { return leftBalance;                           }
    public Double                       getRightBalance()                          { return rightBalance;                          }
    public Double                       getAvgLeftBalance()                        { return avgLeftBalance;                        }
    public Double                       getMax20MinPower()                         { return max20MinPower;                         }
    public Double                       getAvgVerticalOscillation()                { return avgVerticalOscillation;                }
    public Double                       getAvgGroundContactTime()                  { return avgGroundContactTime;                  }
    public Double                       getAvgStrideLength()                       { return avgStrideLength;                       }
    public Double                       getAvgFractionalCadence()                  { return avgFractionalCadence;                  }
    public Double                       getMaxFractionalCadence()                  { return maxFractionalCadence;                  }
    public Double                       getTrainingStressScore()                   { return trainingStressScore;                   }
    public Double                       getIntensityFactor()                       { return intensityFactor;                       }
    public Double                       getVO2MaxValue()                           { return vO2MaxValue;                           }
    public Double                       getAvgVerticalRatio()                      { return avgVerticalRatio;                      }
    public Double                       getAvgGroundContactBalance()               { return avgGroundContactBalance;               }
    public Double                       getLactateThresholdBpm()                   { return lactateThresholdBpm;                   }
    public Double                       getGetlactateThresholdSpeed()              { return getlactateThresholdSpeed;              }
    public Double                       getMaxFtp()                                { return maxFtp;                                }
    public Double                       getAvgStrokeDistance()                     { return avgStrokeDistance;                     }
    public Double                       getAvgStrokeCadence()                      { return avgStrokeCadence;                      }
    public Double                       getMaxStrokeCadence()                      { return maxStrokeCadence;                      }
    public Double                       getAvgStrokes()                            { return avgStrokes;                            }
    public Double                       getMinStrokes()                            { return minStrokes;                            }
    public Double                       getMinTemperature()                        { return minTemperature;                        }
    public Double                       getMaxTemperature()                        { return maxTemperature;                        }
    public Double                       getMinElevation()                          { return minElevation;                          }
    public Double                       getMaxElevation()                          { return maxElevation;                          }
    public Double                       getAvgElevation()                          { return avgElevation;                          }
    public Double                       getAvgDoubleCadence()                      { return avgDoubleCadence;                      }
    public Double                       getMaxDoubleCadence()                      { return maxDoubleCadence;                      }
    public Boolean                      getIsElevationCorrected()                  { return isElevationCorrected;                  }
    public List<SummarizedExerciseSet>  getSummarizedExerciseSets()                { return summarizedExerciseSets;                }
    public Double                       getMaxDepth()                              { return maxDepth;                              }
    public Double                       getAvgDepth()                              { return avgDepth;                              }
    public Double                       getSurfaceInterval()                       { return surfaceInterval;                       }
    public Double                       getStartN2()                               { return startN2;                               }
    public Double                       getEndN2()                                 { return endN2;                                 }
    public Double                       getStartCns()                              { return startCns;                              }
    public Double                       getEndCns()                                { return endCns;                                }
    public Boolean                      getIsDecoDive()                            { return isDecoDive;                            }
    public SummarizedDiveInfoDTO        getSummarizedDiveInfo()                    { return summarizedDiveInfo;                    }
    public Integer                      getDiveCount()                             { return diveCount;                             }
    public List<UserInfoDto>            getActivityLikeAuthors()                   { return activityLikeAuthors;                   }
    public Double                       getAvgVerticalSpeed()                      { return avgVerticalSpeed;                      }
    public Double                       getMaxVerticalSpeed()                      { return maxVerticalSpeed;                      }
    public Double                       getFloorsClimbed()                         { return floorsClimbed;                         }
    public Double                       getFloorsDescended()                       { return floorsDescended;                       }
    public String                       getManufacturer()                          { return manufacturer;                          }
    public Long                         getDiveNumber()                            { return diveNumber;                            }
    public String                       getLocationName()                          { return locationName;                          }
    public Double                       getBottomTime()                            { return bottomTime;                            }
    public Integer                      getLapCount()                              { return lapCount;                              }
    public Double                       getEndLatitude()                           { return endLatitude;                           }
    public Double                       getEndLongitude()                          { return endLongitude;                          }
    public Double                       getFlow()                                  { return flow;                                  }
    public Double                       getGrit()                                  { return grit;                                  }
    public Integer                      getJumpCount()                             { return jumpCount;                             }
    public Double                       getCaloriesEstimated()                     { return caloriesEstimated;                     }
    public Double                       getCaloriesConsumed()                      { return caloriesConsumed;                      }
    public Double                       getWaterEstimated()                        { return waterEstimated;                        }
    public Double                       getWaterConsumed()                         { return waterConsumed;                         }
    public Integer                      getMaxAvgPower_1()                         { return maxAvgPower_1;                         }
    public Integer                      getMaxAvgPower_2()                         { return maxAvgPower_2;                         }
    public Integer                      getMaxAvgPower_5()                         { return maxAvgPower_5;                         }
    public Integer                      getMaxAvgPower_10()                        { return maxAvgPower_10;                        }
    public Integer                      getMaxAvgPower_20()                        { return maxAvgPower_20;                        }
    public Integer                      getMaxAvgPower_30()                        { return maxAvgPower_30;                        }
    public Integer                      getMaxAvgPower_60()                        { return maxAvgPower_60;                        }
    public Integer                      getMaxAvgPower_120()                       { return maxAvgPower_120;                       }
    public Integer                      getMaxAvgPower_300()                       { return maxAvgPower_300;                       }
    public Integer                      getMaxAvgPower_600()                       { return maxAvgPower_600;                       }
    public Integer                      getMaxAvgPower_1200()                      { return maxAvgPower_1200;                      }
    public Integer                      getMaxAvgPower_1800()                      { return maxAvgPower_1800;                      }
    public Integer                      getMaxAvgPower_3600()                      { return maxAvgPower_3600;                      }
    public Integer                      getMaxAvgPower_7200()                      { return maxAvgPower_7200;                      }
    public Integer                      getMaxAvgPower_18000()                     { return maxAvgPower_18000;                     }
    public Boolean                      getExcludeFromPowerCurveReports()          { return excludeFromPowerCurveReports;          }
    public Integer                      getTotalSets()                             { return totalSets;                             }
    public Integer                      getActiveSets()                            { return activeSets;                            }
    public Integer                      getTotalReps()                             { return totalReps;                             }
    public Double                       getMinRespirationRate()                    { return minRespirationRate;                    }
    public Double                       getMaxRespirationRate()                    { return maxRespirationRate;                    }
    public Double                       getAvgRespirationRate()                    { return avgRespirationRate;                    }
    public String                       getTrainingEffectLabel()                   { return trainingEffectLabel;                   }
    public Double                       getActivityTrainingLoad()                  { return activityTrainingLoad;                  }
    public Double                       getAvgFlow()                               { return avgFlow;                               }
    public Double                       getAvgGrit()                               { return avgGrit;                               }
    public Double                       getMinActivityLapDuration()                { return minActivityLapDuration;                }
    public Double                       getAvgStress()                             { return avgStress;                             }
    public Double                       getStartStress()                           { return startStress;                           }
    public Double                       getEndStress()                             { return endStress;                             }
    public Double                       getDifferenceStress()                      { return differenceStress;                      }
    public Double                       getMaxStress()                             { return maxStress;                             }
    public String                       getAerobicTrainingEffectMessage()          { return aerobicTrainingEffectMessage;          }
    public String                       getAnaerobicTrainingEffectMessage()        { return anaerobicTrainingEffectMessage;        }
    public List<MinimalSplitSummaryDTO> getSplitSummaries()                        { return splitSummaries;                        }
    public Boolean                      getIsManualActivity()                      { return isManualActivity;                      }
    public Integer                      getModerateIntensityMinutes()              { return moderateIntensityMinutes;              }
    public Integer                      getVigorousIntensityMinutes()              { return vigorousIntensityMinutes;              }
    public Double                       getMaxBottomTime()                         { return maxBottomTime;                         }
    public Boolean                      getHasSeedFirstbeatProfile()               { return hasSeedFirstbeatProfile;               }
    public Double                       getAvgGradeAdjustedSpeed()                 { return avgGradeAdjustedSpeed;                 }
    public Double                       getAvgWheelchairCadence()                  { return avgWheelchairCadence;                  }
    public Double                       getMaxWheelchairCadence()                  { return maxWheelchairCadence;                  }
    public Double                       getAvgJumpRopeCadence()                    { return avgJumpRopeCadence;                    }
    public Double                       getMaxJumpRopeCadence()                    { return maxJumpRopeCadence;                    }
    public String                       getGameName()                              { return gameName;                              }
    public Integer                      getDifferenceBodyBattery()                 { return differenceBodyBattery;                 }
    public String                       getGameType()                              { return gameType;                              }
    public Double                       getBeginPackWeight()                       { return beginPackWeight;                       }
    public Double                       getFastestSplit_1000()                     { return fastestSplit_1000;                     }
    public Double                       getFastestSplit_1609()                     { return fastestSplit_1609;                     }
    public Double                       getFastestSplit_5000()                     { return fastestSplit_5000;                     }
    public Double                       getFastestSplit_10000()                    { return fastestSplit_10000;                    }
    public Double                       getFastestSplit_21098()                    { return fastestSplit_21098;                    }
    public Double                       getFastestSplit_42195()                    { return fastestSplit_42195;                    }
    public Double                       getFastestSplit_40000()                    { return fastestSplit_40000;                    }
    public Double                       getFastestSplit_100()                      { return fastestSplit_100;                      }
    public Double                       getFastestSplit_400()                      { return fastestSplit_400;                      }
    public Double                       getFastestSplit_750()                      { return fastestSplit_750;                      }
    public Double                       getFastestSplit_1500()                     { return fastestSplit_1500;                     }
    public Double                       getFastestSplit_91()                       { return fastestSplit_91;                       }
    public Double                       getFastestSplit_457()                      { return fastestSplit_457;                      }
    public Double                       getFastestSplit_914()                      { return fastestSplit_914;                      }
    public Double                       getFastestSplit_1508()                     { return fastestSplit_1508;                     }
    public Double                       getImpactLoad()                            { return impactLoad;                            }
    public Double                       getAvgStepSpeedLoss()                      { return avgStepSpeedLoss;                      }
    public Double                       getAvgStepSpeedLossPercent()               { return avgStepSpeedLossPercent;               }
    public Double                       getHrTimeInZone_1()                        { return hrTimeInZone_1;                        }
    public Double                       getHrTimeInZone_2()                        { return hrTimeInZone_2;                        }
    public Double                       getHrTimeInZone_3()                        { return hrTimeInZone_3;                        }
    public Double                       getHrTimeInZone_4()                        { return hrTimeInZone_4;                        }
    public Double                       getHrTimeInZone_5()                        { return hrTimeInZone_5;                        }
    public Double                       getPowerTimeInZone_1()                     { return powerTimeInZone_1;                     }
    public Double                       getPowerTimeInZone_2()                     { return powerTimeInZone_2;                     }
    public Double                       getPowerTimeInZone_3()                     { return powerTimeInZone_3;                     }
    public Double                       getPowerTimeInZone_4()                     { return powerTimeInZone_4;                     }
    public Double                       getPowerTimeInZone_5()                     { return powerTimeInZone_5;                     }
    public Double                       getPowerTimeInZone_6()                     { return powerTimeInZone_6;                     }
    public Double                       getPowerTimeInZone_7()                     { return powerTimeInZone_7;                     }
    public Double                       getLongestPoolApneaInterval()              { return longestPoolApneaInterval;              }
    public Double                       getAvgForce()                              { return avgForce;                              }
    public Double                       getMaxForce()                              { return maxForce;                              }
    public Double                       getNormalizedForce()                       { return normalizedForce;                       }
    public Double                       getPoolApneaBreathHoldDuration()           { return poolApneaBreathHoldDuration;           }
    public DeviceDisplayUnitsDTO        getDeviceDisplayUnitsDTO()                 { return deviceDisplayUnitsDTO;                 }
    public String                       getEndTimeGMT()                            { return endTimeGMT;                            }
    public Boolean                      getQualifyingDive()                        { return qualifyingDive;                        }
    public List<String>                 getMultiDayActivityUUIDs()                 { return multiDayActivityUUIDs;                 }
    public String                       getActivityUUID()                          { return activityUUID;                          }
    public Double                       getCarbonOffset()                          { return carbonOffset;                          }
    public Integer                      getPackWeightCalories()                    { return packWeightCalories;                    }
    public Double                       getStandingTime()                          { return standingTime;                          }
    public Double                       getSeatedTime()                            { return seatedTime;                            }
    public Double                       getMaxStandingPower()                      { return maxStandingPower;                      }
    public Double                       getMaxSeatedPower()                        { return maxSeatedPower;                        }
    public Double                       getAvgStandingPower()                      { return avgStandingPower;                      }
    public Double                       getAvgSeatedPower()                        { return avgSeatedPower;                        }
    public Boolean                      getParent()                                { return parent;                                }
    public Boolean                      getDecoDive()                              { return decoDive;                              }
    public Boolean                      getElevationCorrected()                    { return elevationCorrected;                    }
    public Boolean                      getPr()                                    { return pr;                                    }
    public Boolean                      getManualActivity()                        { return manualActivity;                        }
    public Boolean                      getFavorite()                              { return favorite;                              }
    public Boolean                      getAutoCalcCalories()                      { return autoCalcCalories;                      }
}
