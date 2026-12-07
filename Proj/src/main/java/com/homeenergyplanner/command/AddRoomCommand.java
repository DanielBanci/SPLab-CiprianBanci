package com.homeenergyplanner.command;

import com.homeenergyplanner.model.Room;
import com.homeenergyplanner.service.HomeService;

public class AddRoomCommand implements Command<Room> {
    private final HomeService homeService;
    private final Long homeId;
    private final Room room;

    public AddRoomCommand(HomeService homeService, Long homeId, Room room) {
        this.homeService = homeService;
        this.homeId = homeId;
        this.room = room;
    }

    @Override
    public Room execute() {
        return homeService.addRoom(homeId, room);
    }
}
