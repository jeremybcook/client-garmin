package io.github.jeremybcook.client.garmin.model;


public class SplitSummaryDTO {
    private String        startTimeLocal;
    private String        startTimeGMT;
    private Double        startLatitude;
    private Double        startLongitude;
    private Double        distance;
    private Double        duration;
    private Double        movingDuration;
    private Double        elapsedDuration;
    private Double        elevationGain;
    private Double        elevationLoss;
    private Double        maxElevation;
    private Double        minElevation;
    private Double        avgElevation;
    private Double        averageSpeed;
    private Double        averageMovingSpeed;
    private Double        maxSpeed;
    private Double        calories;
    private Double        bmrCalories;
    private Double        averageHR;
    private Double        maxHR;
    private Double        minHR;
    private Double        averageRunCadence;
    private Double        maxRunCadence;
    private Double        maxLapAvgRunCadence;
    private Double        averageBikeCadence;
    private Double        maxBikeCadence;
    private Double        averageSwimCadence;
    private Double        maxSwimCadence;
    private Double        averageTemperature;
    private Double        maxTemperature;
    private Double        minTemperature;
    private Double        averagePower;
    private Double        maxPower;
    private Double        maxPowerTwentyMinutes;
    private Double        minPower;
    private Double        normalizedPower;
    private Double        functionalThresholdPower;
    private Double        totalWork;
    private Double        leftBalance;
    private Double        rightBalance;
    private Double        leftTorqueEffectiveness;
    private Double        rightTorqueEffectiveness;
    private Double        leftPedalSmoothness;
    private Double        rightPedalSmoothness;
    private Double        groundContactTime;
    private Double        groundContactBalanceLeft;
    private Double        strideLength;
    private Double        verticalOscillation;
    private Double        trainingEffect;
    private Double        anaerobicTrainingEffect;
    private String        aerobicTrainingEffectMessage;
    private String        anaerobicTrainingEffectMessage;
    private Double        trainingStressScore;
    private Double        intensityFactor;
    private Double        poolLength;
    private Integer       numberOfActiveLengths;
    private UnitDTO       unitOfPoolLength;
    private Integer       totalNumberOfStrokes;
    private Double        averageStrokes;
    private Double        minimumStrokes;
    private Double        averageSWOLF;
    private Double        minSWOLF;
    private Double        strokeDistance;
    private Integer       standingCount;
    private Double        seatedTime;
    private Double        standingTime;
    private Double        maxSeatedPower;
    private Double        maxStandingPower;
    private Double        averageSeatedPower;
    private Double        averageStandingPower;
    private Double        maxSeatedCadence;
    private Double        maxStandingCadence;
    private Double        averageSeatedCadence;
    private Double        averageStandingCadence;
    private Double        leftPowerPhaseStart;
    private Double        leftPowerPhaseEnd;
    private Double        leftPowerPhaseArcLength;
    private Double        leftPowerPhaseArcCenter;
    private Double        leftPowerPhasePeakStart;
    private Double        leftPowerPhasePeakEnd;
    private Double        leftPowerPhasePeakArcLength;
    private Double        leftPowerPhasePeakArcCenter;
    private Double        leftPlatformCenterOffset;
    private Double        rightPowerPhaseStart;
    private Double        rightPowerPhaseEnd;
    private Double        rightPowerPhaseArcLength;
    private Double        rightPowerPhaseArcCenter;
    private Double        rightPowerPhasePeakStart;
    private Double        rightPowerPhasePeakEnd;
    private Double        rightPowerPhasePeakArcLength;
    private Double        rightPowerPhasePeakArcCenter;
    private Double        rightPlatformCenterOffset;
    private Double        lactateThresholdHeartRate;
    private Double        averageGforce;
    private Double        maxGforce;
    private Double        verticalRatio;
    private Double        lactateThresholdSpeed;
    private Double        directFunctionalThresholdPower;
    private Double        distancePerStroke;
    private Double        strokeCadence;
    private Double        averageStrokeDistance;
    private Double        averageStrokeCadence;
    private Double        maxStrokeCadence;
    private Integer       riderPosition;
    private Double        startTimeGMTDoubleValue;
    private Integer       totalExerciseReps;
    private Integer       totalReps;
    private Integer       totalSets;
    private Integer       activeSets;
    private Integer       maxLapRepCount;
    private Double        maxDepth;
    private Double        averageDepth;
    private Double        surfaceInterval;
    private Double        startCns;
    private Double        endCns;
    private Double        startN2;
    private Double        endN2;
    private Double        bottomTime;
    private Double        maxBottomTime;
    private String        diveAlert;
    private Double        endLatitude;
    private Double        endLongitude;
    private Boolean       isDecoDive;
    private Double        floorsClimbed;
    private Double        floorsDescended;
    private Double        avgVerticalSpeed;
    private Double        maxVerticalSpeed;
    private Integer       perceivedWorkoutEffort;
    private Double        flow;
    private Double        grit;
    private Integer       jumpCount;
    private Double        caloriesEstimated;
    private Double        caloriesConsumed;
    private Double        waterEstimated;
    private Double        waterConsumed;
    private Double        minRespirationRate;
    private Double        maxRespirationRate;
    private Double        avgRespirationRate;
    private String        trainingEffectLabel;
    private Double        activityTrainingLoad;
    private Double        avgFlow;
    private Double        avgGrit;
    private Double        minActivityLapDuration;
    private Double        startStress;
    private Double        endStress;
    private Double        differenceStress;
    private Integer       directWorkoutFeel;
    private Integer       directWorkoutRpe;
    private Integer       directWorkoutComplianceScore;
    private Double        targetDuration;
    private Double        targetDistance;
    private Double        targetAverageSpeed;
    private Integer       moderateIntensityMinutes;
    private Integer       vigorousIntensityMinutes;
    private Integer       steps;
    private Double        avgStress;
    private Double        maxStress;
    private Integer       recoveryHeartRate;
    private Double        beginPotentialStamina;
    private Double        endPotentialStamina;
    private Double        minAvailableStamina;
    private Double        gainSolarActivityTime;
    private Double        avgSolarChargePercent;
    private Double        avgEbikeAssistLevelPercent;
    private Double        avgGradeAdjustedSpeed;
    private Double        avgWheelchairCadence;
    private Double        maxWheelchairCadence;
    private Double        avgJumpRopeCadence;
    private Double        maxJumpRopeCadence;
    private Double        avgElapsedDurationVerticalSpeed;
    private Double        surfaceTypeUnpavedPercentage;
    private Integer       differenceBodyBattery;
    private Double        beginPackWeight;
    private Double        impactLoad;
    private Double        stepSpeedLoss;
    private Double        stepSpeedLossPercent;
    private Integer       diveCount;
    private Double        longestPoolApneaInterval;
    private Double        avgForce;
    private Double        maxForce;
    private Double        normalizedForce;
    private Double        poolApneaBreathHoldDuration;
    private Integer       avgSpo2;
    private Integer       minSpo2;
    private Integer       maxSpo2;
    private Double        carbonOffset;
    private Integer       packWeightCalories;
    private Integer       messageIndex;
    private String        splitType;
    private Integer       noOfSplits;
    private Double        averagePowerTarget;
    private Integer       numFalls;
    private Integer       numClimbSends;
    private Integer       numClimbsAttempted;
    private Integer       numClimbsCompleted;
    private Double        maxElevationGain;
    private Double        averageElevationGain;
    private Integer       maxDistance;
    private Double        maxDistanceWithPrecision;
    private GradeValueDTO maxGradeValue;
    private String        mode;
    private Integer       gamesWon;
    private Integer       swimStraightnessScore;
    private Double        swimStraightnessExtraDistance;
    private Double        weightedMeanBestFiveMaxSpeedOverTenSeconds;
    private String        maxPisteDifficulty;
    private Double        avgReactionTime;
    private Double        minReactionTime;
    private Double        avgStepFrequency;
    private Double        maxStepFrequency;
    private Double        gctAirTimeRatio;
    private Double        maxAcceleration;
    private Double        avgMaxAcceleration;
    private Double        avgMaxSpeed;
    private Double        minStanceTime;
    private Double        avgStanceTime;
    private Double        avgStanceTimePercent;
    private Double        avgStepLength;
    private Double        maxStepLength;
    private Double        avgDistanceToMaxSpeed;
    private Integer       avgPackWeight;
    private Integer       maxPackWeight;
    private Double        maxDuration;
    private Boolean       decoDive;

    public String        getStartTimeLocal()                             { return startTimeLocal;                             }
    public String        getStartTimeGMT()                               { return startTimeGMT;                               }
    public Double        getStartLatitude()                              { return startLatitude;                              }
    public Double        getStartLongitude()                             { return startLongitude;                             }
    public Double        getDistance()                                   { return distance;                                   }
    public Double        getDuration()                                   { return duration;                                   }
    public Double        getMovingDuration()                             { return movingDuration;                             }
    public Double        getElapsedDuration()                            { return elapsedDuration;                            }
    public Double        getElevationGain()                              { return elevationGain;                              }
    public Double        getElevationLoss()                              { return elevationLoss;                              }
    public Double        getMaxElevation()                               { return maxElevation;                               }
    public Double        getMinElevation()                               { return minElevation;                               }
    public Double        getAvgElevation()                               { return avgElevation;                               }
    public Double        getAverageSpeed()                               { return averageSpeed;                               }
    public Double        getAverageMovingSpeed()                         { return averageMovingSpeed;                         }
    public Double        getMaxSpeed()                                   { return maxSpeed;                                   }
    public Double        getCalories()                                   { return calories;                                   }
    public Double        getBmrCalories()                                { return bmrCalories;                                }
    public Double        getAverageHR()                                  { return averageHR;                                  }
    public Double        getMaxHR()                                      { return maxHR;                                      }
    public Double        getMinHR()                                      { return minHR;                                      }
    public Double        getAverageRunCadence()                          { return averageRunCadence;                          }
    public Double        getMaxRunCadence()                              { return maxRunCadence;                              }
    public Double        getMaxLapAvgRunCadence()                        { return maxLapAvgRunCadence;                        }
    public Double        getAverageBikeCadence()                         { return averageBikeCadence;                         }
    public Double        getMaxBikeCadence()                             { return maxBikeCadence;                             }
    public Double        getAverageSwimCadence()                         { return averageSwimCadence;                         }
    public Double        getMaxSwimCadence()                             { return maxSwimCadence;                             }
    public Double        getAverageTemperature()                         { return averageTemperature;                         }
    public Double        getMaxTemperature()                             { return maxTemperature;                             }
    public Double        getMinTemperature()                             { return minTemperature;                             }
    public Double        getAveragePower()                               { return averagePower;                               }
    public Double        getMaxPower()                                   { return maxPower;                                   }
    public Double        getMaxPowerTwentyMinutes()                      { return maxPowerTwentyMinutes;                      }
    public Double        getMinPower()                                   { return minPower;                                   }
    public Double        getNormalizedPower()                            { return normalizedPower;                            }
    public Double        getFunctionalThresholdPower()                   { return functionalThresholdPower;                   }
    public Double        getTotalWork()                                  { return totalWork;                                  }
    public Double        getLeftBalance()                                { return leftBalance;                                }
    public Double        getRightBalance()                               { return rightBalance;                               }
    public Double        getLeftTorqueEffectiveness()                    { return leftTorqueEffectiveness;                    }
    public Double        getRightTorqueEffectiveness()                   { return rightTorqueEffectiveness;                   }
    public Double        getLeftPedalSmoothness()                        { return leftPedalSmoothness;                        }
    public Double        getRightPedalSmoothness()                       { return rightPedalSmoothness;                       }
    public Double        getGroundContactTime()                          { return groundContactTime;                          }
    public Double        getGroundContactBalanceLeft()                   { return groundContactBalanceLeft;                   }
    public Double        getStrideLength()                               { return strideLength;                               }
    public Double        getVerticalOscillation()                        { return verticalOscillation;                        }
    public Double        getTrainingEffect()                             { return trainingEffect;                             }
    public Double        getAnaerobicTrainingEffect()                    { return anaerobicTrainingEffect;                    }
    public String        getAerobicTrainingEffectMessage()               { return aerobicTrainingEffectMessage;               }
    public String        getAnaerobicTrainingEffectMessage()             { return anaerobicTrainingEffectMessage;             }
    public Double        getTrainingStressScore()                        { return trainingStressScore;                        }
    public Double        getIntensityFactor()                            { return intensityFactor;                            }
    public Double        getPoolLength()                                 { return poolLength;                                 }
    public Integer       getNumberOfActiveLengths()                      { return numberOfActiveLengths;                      }
    public UnitDTO       getUnitOfPoolLength()                           { return unitOfPoolLength;                           }
    public Integer       getTotalNumberOfStrokes()                       { return totalNumberOfStrokes;                       }
    public Double        getAverageStrokes()                             { return averageStrokes;                             }
    public Double        getMinimumStrokes()                             { return minimumStrokes;                             }
    public Double        getAverageSWOLF()                               { return averageSWOLF;                               }
    public Double        getMinSWOLF()                                   { return minSWOLF;                                   }
    public Double        getStrokeDistance()                             { return strokeDistance;                             }
    public Integer       getStandingCount()                              { return standingCount;                              }
    public Double        getSeatedTime()                                 { return seatedTime;                                 }
    public Double        getStandingTime()                               { return standingTime;                               }
    public Double        getMaxSeatedPower()                             { return maxSeatedPower;                             }
    public Double        getMaxStandingPower()                           { return maxStandingPower;                           }
    public Double        getAverageSeatedPower()                         { return averageSeatedPower;                         }
    public Double        getAverageStandingPower()                       { return averageStandingPower;                       }
    public Double        getMaxSeatedCadence()                           { return maxSeatedCadence;                           }
    public Double        getMaxStandingCadence()                         { return maxStandingCadence;                         }
    public Double        getAverageSeatedCadence()                       { return averageSeatedCadence;                       }
    public Double        getAverageStandingCadence()                     { return averageStandingCadence;                     }
    public Double        getLeftPowerPhaseStart()                        { return leftPowerPhaseStart;                        }
    public Double        getLeftPowerPhaseEnd()                          { return leftPowerPhaseEnd;                          }
    public Double        getLeftPowerPhaseArcLength()                    { return leftPowerPhaseArcLength;                    }
    public Double        getLeftPowerPhaseArcCenter()                    { return leftPowerPhaseArcCenter;                    }
    public Double        getLeftPowerPhasePeakStart()                    { return leftPowerPhasePeakStart;                    }
    public Double        getLeftPowerPhasePeakEnd()                      { return leftPowerPhasePeakEnd;                      }
    public Double        getLeftPowerPhasePeakArcLength()                { return leftPowerPhasePeakArcLength;                }
    public Double        getLeftPowerPhasePeakArcCenter()                { return leftPowerPhasePeakArcCenter;                }
    public Double        getLeftPlatformCenterOffset()                   { return leftPlatformCenterOffset;                   }
    public Double        getRightPowerPhaseStart()                       { return rightPowerPhaseStart;                       }
    public Double        getRightPowerPhaseEnd()                         { return rightPowerPhaseEnd;                         }
    public Double        getRightPowerPhaseArcLength()                   { return rightPowerPhaseArcLength;                   }
    public Double        getRightPowerPhaseArcCenter()                   { return rightPowerPhaseArcCenter;                   }
    public Double        getRightPowerPhasePeakStart()                   { return rightPowerPhasePeakStart;                   }
    public Double        getRightPowerPhasePeakEnd()                     { return rightPowerPhasePeakEnd;                     }
    public Double        getRightPowerPhasePeakArcLength()               { return rightPowerPhasePeakArcLength;               }
    public Double        getRightPowerPhasePeakArcCenter()               { return rightPowerPhasePeakArcCenter;               }
    public Double        getRightPlatformCenterOffset()                  { return rightPlatformCenterOffset;                  }
    public Double        getLactateThresholdHeartRate()                  { return lactateThresholdHeartRate;                  }
    public Double        getAverageGforce()                              { return averageGforce;                              }
    public Double        getMaxGforce()                                  { return maxGforce;                                  }
    public Double        getVerticalRatio()                              { return verticalRatio;                              }
    public Double        getLactateThresholdSpeed()                      { return lactateThresholdSpeed;                      }
    public Double        getDirectFunctionalThresholdPower()             { return directFunctionalThresholdPower;             }
    public Double        getDistancePerStroke()                          { return distancePerStroke;                          }
    public Double        getStrokeCadence()                              { return strokeCadence;                              }
    public Double        getAverageStrokeDistance()                      { return averageStrokeDistance;                      }
    public Double        getAverageStrokeCadence()                       { return averageStrokeCadence;                       }
    public Double        getMaxStrokeCadence()                           { return maxStrokeCadence;                           }
    public Integer       getRiderPosition()                              { return riderPosition;                              }
    public Double        getStartTimeGMTDoubleValue()                    { return startTimeGMTDoubleValue;                    }
    public Integer       getTotalExerciseReps()                          { return totalExerciseReps;                          }
    public Integer       getTotalReps()                                  { return totalReps;                                  }
    public Integer       getTotalSets()                                  { return totalSets;                                  }
    public Integer       getActiveSets()                                 { return activeSets;                                 }
    public Integer       getMaxLapRepCount()                             { return maxLapRepCount;                             }
    public Double        getMaxDepth()                                   { return maxDepth;                                   }
    public Double        getAverageDepth()                               { return averageDepth;                               }
    public Double        getSurfaceInterval()                            { return surfaceInterval;                            }
    public Double        getStartCns()                                   { return startCns;                                   }
    public Double        getEndCns()                                     { return endCns;                                     }
    public Double        getStartN2()                                    { return startN2;                                    }
    public Double        getEndN2()                                      { return endN2;                                      }
    public Double        getBottomTime()                                 { return bottomTime;                                 }
    public Double        getMaxBottomTime()                              { return maxBottomTime;                              }
    public String        getDiveAlert()                                  { return diveAlert;                                  }
    public Double        getEndLatitude()                                { return endLatitude;                                }
    public Double        getEndLongitude()                               { return endLongitude;                               }
    public Boolean       getIsDecoDive()                                 { return isDecoDive;                                 }
    public Double        getFloorsClimbed()                              { return floorsClimbed;                              }
    public Double        getFloorsDescended()                            { return floorsDescended;                            }
    public Double        getAvgVerticalSpeed()                           { return avgVerticalSpeed;                           }
    public Double        getMaxVerticalSpeed()                           { return maxVerticalSpeed;                           }
    public Integer       getPerceivedWorkoutEffort()                     { return perceivedWorkoutEffort;                     }
    public Double        getFlow()                                       { return flow;                                       }
    public Double        getGrit()                                       { return grit;                                       }
    public Integer       getJumpCount()                                  { return jumpCount;                                  }
    public Double        getCaloriesEstimated()                          { return caloriesEstimated;                          }
    public Double        getCaloriesConsumed()                           { return caloriesConsumed;                           }
    public Double        getWaterEstimated()                             { return waterEstimated;                             }
    public Double        getWaterConsumed()                              { return waterConsumed;                              }
    public Double        getMinRespirationRate()                         { return minRespirationRate;                         }
    public Double        getMaxRespirationRate()                         { return maxRespirationRate;                         }
    public Double        getAvgRespirationRate()                         { return avgRespirationRate;                         }
    public String        getTrainingEffectLabel()                        { return trainingEffectLabel;                        }
    public Double        getActivityTrainingLoad()                       { return activityTrainingLoad;                       }
    public Double        getAvgFlow()                                    { return avgFlow;                                    }
    public Double        getAvgGrit()                                    { return avgGrit;                                    }
    public Double        getMinActivityLapDuration()                     { return minActivityLapDuration;                     }
    public Double        getStartStress()                                { return startStress;                                }
    public Double        getEndStress()                                  { return endStress;                                  }
    public Double        getDifferenceStress()                           { return differenceStress;                           }
    public Integer       getDirectWorkoutFeel()                          { return directWorkoutFeel;                          }
    public Integer       getDirectWorkoutRpe()                           { return directWorkoutRpe;                           }
    public Integer       getDirectWorkoutComplianceScore()               { return directWorkoutComplianceScore;               }
    public Double        getTargetDuration()                             { return targetDuration;                             }
    public Double        getTargetDistance()                             { return targetDistance;                             }
    public Double        getTargetAverageSpeed()                         { return targetAverageSpeed;                         }
    public Integer       getModerateIntensityMinutes()                   { return moderateIntensityMinutes;                   }
    public Integer       getVigorousIntensityMinutes()                   { return vigorousIntensityMinutes;                   }
    public Integer       getSteps()                                      { return steps;                                      }
    public Double        getAvgStress()                                  { return avgStress;                                  }
    public Double        getMaxStress()                                  { return maxStress;                                  }
    public Integer       getRecoveryHeartRate()                          { return recoveryHeartRate;                          }
    public Double        getBeginPotentialStamina()                      { return beginPotentialStamina;                      }
    public Double        getEndPotentialStamina()                        { return endPotentialStamina;                        }
    public Double        getMinAvailableStamina()                        { return minAvailableStamina;                        }
    public Double        getGainSolarActivityTime()                      { return gainSolarActivityTime;                      }
    public Double        getAvgSolarChargePercent()                      { return avgSolarChargePercent;                      }
    public Double        getAvgEbikeAssistLevelPercent()                 { return avgEbikeAssistLevelPercent;                 }
    public Double        getAvgGradeAdjustedSpeed()                      { return avgGradeAdjustedSpeed;                      }
    public Double        getAvgWheelchairCadence()                       { return avgWheelchairCadence;                       }
    public Double        getMaxWheelchairCadence()                       { return maxWheelchairCadence;                       }
    public Double        getAvgJumpRopeCadence()                         { return avgJumpRopeCadence;                         }
    public Double        getMaxJumpRopeCadence()                         { return maxJumpRopeCadence;                         }
    public Double        getAvgElapsedDurationVerticalSpeed()            { return avgElapsedDurationVerticalSpeed;            }
    public Double        getSurfaceTypeUnpavedPercentage()               { return surfaceTypeUnpavedPercentage;               }
    public Integer       getDifferenceBodyBattery()                      { return differenceBodyBattery;                      }
    public Double        getBeginPackWeight()                            { return beginPackWeight;                            }
    public Double        getImpactLoad()                                 { return impactLoad;                                 }
    public Double        getStepSpeedLoss()                              { return stepSpeedLoss;                              }
    public Double        getStepSpeedLossPercent()                       { return stepSpeedLossPercent;                       }
    public Integer       getDiveCount()                                  { return diveCount;                                  }
    public Double        getLongestPoolApneaInterval()                   { return longestPoolApneaInterval;                   }
    public Double        getAvgForce()                                   { return avgForce;                                   }
    public Double        getMaxForce()                                   { return maxForce;                                   }
    public Double        getNormalizedForce()                            { return normalizedForce;                            }
    public Double        getPoolApneaBreathHoldDuration()                { return poolApneaBreathHoldDuration;                }
    public Integer       getAvgSpo2()                                    { return avgSpo2;                                    }
    public Integer       getMinSpo2()                                    { return minSpo2;                                    }
    public Integer       getMaxSpo2()                                    { return maxSpo2;                                    }
    public Double        getCarbonOffset()                               { return carbonOffset;                               }
    public Integer       getPackWeightCalories()                         { return packWeightCalories;                         }
    public Integer       getMessageIndex()                               { return messageIndex;                               }
    public String        getSplitType()                                  { return splitType;                                  }
    public Integer       getNoOfSplits()                                 { return noOfSplits;                                 }
    public Double        getAveragePowerTarget()                         { return averagePowerTarget;                         }
    public Integer       getNumFalls()                                   { return numFalls;                                   }
    public Integer       getNumClimbSends()                              { return numClimbSends;                              }
    public Integer       getNumClimbsAttempted()                         { return numClimbsAttempted;                         }
    public Integer       getNumClimbsCompleted()                         { return numClimbsCompleted;                         }
    public Double        getMaxElevationGain()                           { return maxElevationGain;                           }
    public Double        getAverageElevationGain()                       { return averageElevationGain;                       }
    public Integer       getMaxDistance()                                { return maxDistance;                                }
    public Double        getMaxDistanceWithPrecision()                   { return maxDistanceWithPrecision;                   }
    public GradeValueDTO getMaxGradeValue()                              { return maxGradeValue;                              }
    public String        getMode()                                       { return mode;                                       }
    public Integer       getGamesWon()                                   { return gamesWon;                                   }
    public Integer       getSwimStraightnessScore()                      { return swimStraightnessScore;                      }
    public Double        getSwimStraightnessExtraDistance()              { return swimStraightnessExtraDistance;              }
    public Double        getWeightedMeanBestFiveMaxSpeedOverTenSeconds() { return weightedMeanBestFiveMaxSpeedOverTenSeconds; }
    public String        getMaxPisteDifficulty()                         { return maxPisteDifficulty;                         }
    public Double        getAvgReactionTime()                            { return avgReactionTime;                            }
    public Double        getMinReactionTime()                            { return minReactionTime;                            }
    public Double        getAvgStepFrequency()                           { return avgStepFrequency;                           }
    public Double        getMaxStepFrequency()                           { return maxStepFrequency;                           }
    public Double        getGctAirTimeRatio()                            { return gctAirTimeRatio;                            }
    public Double        getMaxAcceleration()                            { return maxAcceleration;                            }
    public Double        getAvgMaxAcceleration()                         { return avgMaxAcceleration;                         }
    public Double        getAvgMaxSpeed()                                { return avgMaxSpeed;                                }
    public Double        getMinStanceTime()                              { return minStanceTime;                              }
    public Double        getAvgStanceTime()                              { return avgStanceTime;                              }
    public Double        getAvgStanceTimePercent()                       { return avgStanceTimePercent;                       }
    public Double        getAvgStepLength()                              { return avgStepLength;                              }
    public Double        getMaxStepLength()                              { return maxStepLength;                              }
    public Double        getAvgDistanceToMaxSpeed()                      { return avgDistanceToMaxSpeed;                      }
    public Integer       getAvgPackWeight()                              { return avgPackWeight;                              }
    public Integer       getMaxPackWeight()                              { return maxPackWeight;                              }
    public Double        getMaxDuration()                                { return maxDuration;                                }
    public Boolean       getDecoDive()                                   { return decoDive;                                   }
}
