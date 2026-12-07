package com.homeenergyplanner.command;

import com.homeenergyplanner.model.Home;
import com.homeenergyplanner.service.HomeService;

public class AddHomeCommand implements Command<Home>{
    private final HomeService homeService;
    private final Home home;

    public AddHomeCommand(HomeService homeService, Home home) {
        this.homeService = homeService;
        this.home = home;
    }

    @Override
    public Home execute() {
        return homeService.addHome(home);
    }
}
