package com.homeenergyplanner.command;

import com.homeenergyplanner.model.Room;
import com.homeenergyplanner.service.HomeService;

public class GetRoomByIdCommand implements Command<Room>{
    private final HomeService homeService;
    private final Long homeId;
    private final Long roomId;

    public GetRoomByIdCommand(HomeService homeService, Long homeId, Long roomId) {
        this.homeService = homeService;
        this.homeId = homeId;
        this.roomId = roomId;
    }

    @Override
    public Room execute() {
        return homeService.getRoomById(homeId, roomId);
    }
}
