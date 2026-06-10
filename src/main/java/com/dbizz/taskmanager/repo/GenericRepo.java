package com.dbizz.taskmanager.repo;

import java.util.List;

public interface GenericRepo<T> {
    public void save(T entity);
    public void update(T entity);
    public T findById(Long id);
    public List<T> findAll();
    public void delete(Long id);
    public Long count();
}
