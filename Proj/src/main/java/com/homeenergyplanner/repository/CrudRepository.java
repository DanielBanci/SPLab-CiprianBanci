package com.homeenergyplanner.repository;

import java.util.List;
import java.util.Optional;

public interface CrudRepository<T, ID>{
    List<T> findAll();
    Optional<T> findById(ID id);
    T save(T t);
    T saveAndFlush(T t);
    void delete(T t);
    long count();
}
