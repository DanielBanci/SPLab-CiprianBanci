package com.homeenergyplanner.service;

import com.homeenergyplanner.model.Device;
import com.homeenergyplanner.model.Home;
import com.homeenergyplanner.model.Room;
import com.homeenergyplanner.repository.CrudRepository;
import com.homeenergyplanner.visitor.SummaryReport;
import com.homeenergyplanner.visitor.SummaryVisitor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
public class HomeService {
    private final CrudRepository<Home, Long> crudRepository;

    @Autowired
    public HomeService(CrudRepository<Home, Long> crudRepository){
        this.crudRepository = crudRepository;
    }

    @Transactional(readOnly = true)
    public List<Home> getAllHomes(){
        return crudRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Home getHomeById(Long homeId){
        return crudRepository.findById(homeId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Home with id = " + homeId + " not found"));
    }

    @Transactional(readOnly = true)
    public Room getRoomById(Long homeId, Long roomId){
        Home home = getHomeById(homeId);

        return home.getRooms().stream()
                .filter(r -> roomId.equals(r.getId()))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Room with id = " + roomId + " not found"));

    }

    public Home addHome(Home home){
        return crudRepository.save(home);
    }

    public Room addRoom(Long homeId, Room room){
        Home home = getHomeById(homeId);
        home.addRoom(room);
        Home updatedHome = crudRepository.saveAndFlush(home);
        return updatedHome.getRooms().get(updatedHome.getRooms().size() - 1);
    }

    public Device addDevice(Long homeId, Long roomId, Device device){
        Home home = getHomeById(homeId);
        Room room = getRoomById(homeId, roomId);
        room.addDevice(device);

        Home updatedHome = crudRepository.saveAndFlush(home);
        Room updatedRoom = getRoomById(updatedHome.getId(), roomId);
        return updatedRoom.getDevices().get(updatedRoom.getDevices().size() - 1);
    }

    public void deleteHome(Long homeId){
        Home home = getHomeById(homeId);
        crudRepository.delete(home);
    }

    public void deleteRoom(Long homeId, Long roomId){
        Home home = getHomeById(homeId);
        Room room = getRoomById(homeId, roomId);

        home.removeRoom(room);
        crudRepository.save(home);
    }

    public void deleteDevice(Long homeId, Long roomId, Long deviceId){
        Home home = getHomeById(homeId);
        Room room = getRoomById(homeId, roomId);
        Device device = room.getDevices().stream()
                .filter(d -> deviceId.equals(d.getId()))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Room with id = " + roomId + " not found"));

        room.removeDevice(device);
        crudRepository.save(home);
    }

    public SummaryReport getHomeSummary(Long homeId){
        Home home = getHomeById(homeId);
        SummaryVisitor visitor = new SummaryVisitor();
        home.accept(visitor);
        return visitor.getReport();
    }

    public SummaryReport getRoomSummary(Long homeId, Long roomId){
        Room room = getRoomById(homeId, roomId);
        SummaryVisitor visitor = new SummaryVisitor();
        room.accept(visitor);
        return visitor.getReport();
    }
}
