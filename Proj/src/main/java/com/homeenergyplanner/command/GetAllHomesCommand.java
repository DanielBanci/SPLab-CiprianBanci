package com.homeenergyplanner.command;

import com.homeenergyplanner.model.Home;
import com.homeenergyplanner.service.HomeService;

import java.util.List;

public class GetAllHomesCommand implements Command<List<Home>>{
    private final HomeService homeService;

    public GetAllHomesCommand(HomeService homeService) {
        this.homeService = homeService;
    }

    @Override
    public List<Home> execute() {
        return homeService.getAllHomes();
    }
}
