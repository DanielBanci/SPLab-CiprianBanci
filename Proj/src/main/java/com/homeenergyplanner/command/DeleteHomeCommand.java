package com.homeenergyplanner.command;

import com.homeenergyplanner.service.HomeService;

public class DeleteHomeCommand implements Command<Void> {
    private final HomeService homeService;
    private final Long homeId;

    public DeleteHomeCommand(HomeService homeService, Long homeId) {
        this.homeService = homeService;
        this.homeId = homeId;
    }

    @Override
    public Void execute() {
        homeService.deleteHome(homeId);
        return null;
    }
}
