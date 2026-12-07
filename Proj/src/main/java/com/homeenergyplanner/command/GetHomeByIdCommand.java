package com.homeenergyplanner.command;

import com.homeenergyplanner.model.Home;
import com.homeenergyplanner.service.HomeService;

public class GetHomeByIdCommand implements Command<Home>{
    private final HomeService homeService;
    private final Long homeId;

    public GetHomeByIdCommand(HomeService homeService, Long homeId) {
        this.homeService = homeService;
        this.homeId = homeId;
    }

    @Override
    public Home execute() {
        return homeService.getHomeById(homeId);
    }
}
