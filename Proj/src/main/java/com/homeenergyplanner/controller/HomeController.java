package com.homeenergyplanner.controller;

import com.homeenergyplanner.command.*;
import com.homeenergyplanner.model.Device;
import com.homeenergyplanner.model.Home;
import com.homeenergyplanner.model.Room;
import com.homeenergyplanner.service.HomeService;
import com.homeenergyplanner.visitor.SummaryReport;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/homes")
public class HomeController {
    private final HomeService homeService;
    private final CommandExecutor commandExecutor;

    @Autowired
    public HomeController(HomeService homeService, CommandExecutor commandExecutor) {
        this.homeService = homeService;
        this.commandExecutor = commandExecutor;
    }

    @GetMapping
    public List<Home> getAllHomes(){
        return commandExecutor.execute(new GetAllHomesCommand(homeService));
    }

    @GetMapping("/{homeId}")
    public Home getHomeById(@PathVariable Long homeId){
        return commandExecutor.execute(new GetHomeByIdCommand(homeService, homeId));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Home createHome(@RequestBody Home home){
        return commandExecutor.execute(new AddHomeCommand(homeService, home));
    }

    @DeleteMapping("/{homeId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteHome(@PathVariable Long homeId){
        commandExecutor.execute(new DeleteHomeCommand(homeService, homeId));
    }

    @GetMapping("/{homeId}/rooms/{roomId}")
    public Room getRoomById(@PathVariable Long homeId, @PathVariable Long roomId){
        return commandExecutor.execute(new GetRoomByIdCommand(homeService, homeId, roomId));
    }

    @PostMapping("/{homeId}/rooms")
    @ResponseStatus(HttpStatus.CREATED)
    public Room addRoom(@PathVariable Long homeId, @RequestBody Room room){
        return commandExecutor.execute(new AddRoomCommand(homeService, homeId, room));
    }

    @DeleteMapping("/{homeId}/rooms/{roomId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteRoom(@PathVariable Long homeId, @PathVariable Long roomId){
        commandExecutor.execute(new DeleteRoomCommand(homeService, homeId, roomId));
    }

    @PostMapping("/{homeId}/rooms/{roomId}/devices")
    @ResponseStatus(HttpStatus.CREATED)
    public Device addDevice(@PathVariable Long homeId, @PathVariable Long roomId,
                            @RequestBody Device device){
        return commandExecutor.execute(new AddDeviceCommand(homeService, homeId, roomId, device));
    }

    @DeleteMapping("/{homeId}/rooms/{roomId}/devices/{deviceId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteDevice(@PathVariable Long homeId, @PathVariable Long roomId,
                             @PathVariable Long deviceId){
        commandExecutor.execute(new DeleteDeviceCommand(homeService, homeId, roomId, deviceId));
    }

    @GetMapping("/{homeId}/summary")
    public SummaryReport getHomeSummary(@PathVariable Long homeId){
        return commandExecutor.execute(new GetHomeSummaryCommand(homeService, homeId));
    }

    @GetMapping("/{homeId}/rooms/{roomId}/summary")
    public SummaryReport getRoomSummary(@PathVariable Long homeId, @PathVariable Long roomId){
        return commandExecutor.execute(new GetRoomSummaryCommand(homeService, homeId, roomId));
    }
}
