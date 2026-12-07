package com.homeenergyplanner.command;

import com.homeenergyplanner.model.Device;
import com.homeenergyplanner.service.HomeService;

public class AddDeviceCommand implements Command<Device>{
    private final HomeService homeService;
    private final Long homeId;
    private final Long roomId;
    private final Device device;

    public AddDeviceCommand(HomeService homeService, Long homeId, Long roomId, Device device) {
        this.homeService = homeService;
        this.homeId = homeId;
        this.roomId = roomId;
        this.device = device;
    }

    @Override
    public Device execute() {
        return homeService.addDevice(homeId, roomId, device);
    }
}
