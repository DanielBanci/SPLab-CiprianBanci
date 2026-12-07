package com.homeenergyplanner.command;

import com.homeenergyplanner.service.HomeService;

public class DeleteRoomCommand implements Command<Void> {
    private final HomeService homeService;
    private final Long homeId;
    private final Long roomId;

    public DeleteRoomCommand(HomeService homeService, Long homeId, Long roomId) {
        this.homeService = homeService;
        this.homeId = homeId;
        this.roomId = roomId;
    }

    @Override
    public Void execute() {
        homeService.deleteRoom(homeId, roomId);
        return null;
    }
}
