package com.homeenergyplanner.repository;

import com.homeenergyplanner.model.Home;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class HomeRepositoryAdapter implements CrudRepository<Home, Long>{
    private final HomeRepository homeRepository;

    public HomeRepositoryAdapter(HomeRepository homeRepository) {
        this.homeRepository = homeRepository;
    }

    @Override
    public List<Home> findAll() {
        return homeRepository.findAll();
    }

    @Override
    public Optional<Home> findById(Long aLong) {
        return homeRepository.findById(aLong);
    }

    @Override
    public Home save(Home home) {
        return homeRepository.save(home);
    }

    @Override
    public Home saveAndFlush(Home home) {
        return homeRepository.saveAndFlush(home);
    }

    @Override
    public void delete(Home home) {
        homeRepository.delete(home);
    }

    @Override
    public long count() {
        return homeRepository.count();
    }
}
