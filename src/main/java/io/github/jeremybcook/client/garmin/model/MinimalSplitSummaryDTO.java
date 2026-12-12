package io.github.jeremybcook.client.garmin.model;


public class MinimalSplitSummaryDTO {
    private Integer       noOfSplits;
    private GradeValueDTO maxGradeValue;
    private Double        totalAscent;
    private Double        duration;
    private String        splitType;
    private Integer       numClimbSends;
    private Double        maxElevationGain;
    private Double        averageElevationGain;
    private Integer       maxDistance;
    private Double        maxDistanceWithPrecision;
    private Double        distance;
    private Double        averageSpeed;
    private Double        maxSpeed;
    private String        mode;
    private Integer       numFalls;
    private Double        avgStress;
    private Double        avgStressWin;
    private Double        avgStressLoss;
    private Double        avgStressDraw;
    private Integer       gamesWon;
    private Integer       gamesNotWon;
    private Double        gamesAverageWon;
    private Double        elevationLoss;
    private Integer       maxPackWeight;
    private Integer       avgPackWeight;
    private Double        maxDuration;
    private Double        avgReactionTime;
    private Double        minReactionTime;
    private Double        avgDistanceToMaxSpeed;
    private Double        avgStepFrequency;
    private Double        maxStepFrequency;
    private Double        avgStepLength;
    private Double        verticalRatio;
    private Double        verticalOscillation;
    private Double        avgGroundContactBalanceLeft;
    private Double        avgGroundContactTime;
    private Double        avgStanceTimePercent;

    public Integer       getNoOfSplits()                  { return noOfSplits;                  }
    public GradeValueDTO getMaxGradeValue()               { return maxGradeValue;               }
    public Double        getTotalAscent()                 { return totalAscent;                 }
    public Double        getDuration()                    { return duration;                    }
    public String        getSplitType()                   { return splitType;                   }
    public Integer       getNumClimbSends()               { return numClimbSends;               }
    public Double        getMaxElevationGain()            { return maxElevationGain;            }
    public Double        getAverageElevationGain()        { return averageElevationGain;        }
    public Integer       getMaxDistance()                 { return maxDistance;                 }
    public Double        getMaxDistanceWithPrecision()    { return maxDistanceWithPrecision;    }
    public Double        getDistance()                    { return distance;                    }
    public Double        getAverageSpeed()                { return averageSpeed;                }
    public Double        getMaxSpeed()                    { return maxSpeed;                    }
    public String        getMode()                        { return mode;                        }
    public Integer       getNumFalls()                    { return numFalls;                    }
    public Double        getAvgStress()                   { return avgStress;                   }
    public Double        getAvgStressWin()                { return avgStressWin;                }
    public Double        getAvgStressLoss()               { return avgStressLoss;               }
    public Double        getAvgStressDraw()               { return avgStressDraw;               }
    public Integer       getGamesWon()                    { return gamesWon;                    }
    public Integer       getGamesNotWon()                 { return gamesNotWon;                 }
    public Double        getGamesAverageWon()             { return gamesAverageWon;             }
    public Double        getElevationLoss()               { return elevationLoss;               }
    public Integer       getMaxPackWeight()               { return maxPackWeight;               }
    public Integer       getAvgPackWeight()               { return avgPackWeight;               }
    public Double        getMaxDuration()                 { return maxDuration;                 }
    public Double        getAvgReactionTime()             { return avgReactionTime;             }
    public Double        getMinReactionTime()             { return minReactionTime;             }
    public Double        getAvgDistanceToMaxSpeed()       { return avgDistanceToMaxSpeed;       }
    public Double        getAvgStepFrequency()            { return avgStepFrequency;            }
    public Double        getMaxStepFrequency()            { return maxStepFrequency;            }
    public Double        getAvgStepLength()               { return avgStepLength;               }
    public Double        getVerticalRatio()               { return verticalRatio;               }
    public Double        getVerticalOscillation()         { return verticalOscillation;         }
    public Double        getAvgGroundContactBalanceLeft() { return avgGroundContactBalanceLeft; }
    public Double        getAvgGroundContactTime()        { return avgGroundContactTime;        }
    public Double        getAvgStanceTimePercent()        { return avgStanceTimePercent;        }
}
