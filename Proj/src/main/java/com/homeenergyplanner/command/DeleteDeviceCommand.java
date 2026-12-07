package com.homeenergyplanner.command;

import com.homeenergyplanner.service.HomeService;

public class DeleteDeviceCommand implements Command<Void> {
    private final HomeService homeService;
    private final Long homeId;
    private final Long roomId;
    private final Long deviceId;

    public DeleteDeviceCommand(HomeService homeService, Long homeId, Long roomId, Long deviceId) {
        this.homeService = homeService;
        this.homeId = homeId;
        this.roomId = roomId;
        this.deviceId = deviceId;
    }

    @Override
    public Void execute() {
        homeService.deleteDevice(homeId, roomId, deviceId);
        return null;
    }
}
