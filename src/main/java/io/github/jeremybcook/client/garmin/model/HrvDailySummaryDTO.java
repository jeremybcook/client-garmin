package io.github.jeremybcook.client.garmin.model;

import java.util.List;

public class HrvDailySummaryDTO {
    private List<HrvSummaryDTO> hrvSummaries;
    private Long                userProfilePk;

    public List<HrvSummaryDTO> getHrvSummaries()  { return hrvSummaries;  }
    public Long                getUserProfilePk() { return userProfilePk; }
}
