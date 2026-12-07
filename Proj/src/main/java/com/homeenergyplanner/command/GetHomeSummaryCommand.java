package com.homeenergyplanner.command;

import com.homeenergyplanner.service.HomeService;
import com.homeenergyplanner.visitor.SummaryReport;

public class GetHomeSummaryCommand implements Command<SummaryReport> {
    private final HomeService homeService;
    private final Long homeId;

    public GetHomeSummaryCommand(HomeService homeService, Long homeId) {
        this.homeService = homeService;
        this.homeId = homeId;
    }

    @Override
    public SummaryReport execute() {
        return homeService.getHomeSummary(homeId);
    }
}
