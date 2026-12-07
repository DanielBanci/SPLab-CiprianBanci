package com.homeenergyplanner.command;

import com.homeenergyplanner.service.HomeService;
import com.homeenergyplanner.visitor.SummaryReport;

public class GetRoomSummaryCommand implements Command<SummaryReport> {
    private final HomeService homeService;
    private final Long homeId;
    private final Long roomId;

    public GetRoomSummaryCommand(HomeService homeService, Long homeId, Long roomId) {
        this.homeService = homeService;
        this.homeId = homeId;
        this.roomId = roomId;
    }

    @Override
    public SummaryReport execute() {
        return homeService.getRoomSummary(homeId, roomId);
    }
}
