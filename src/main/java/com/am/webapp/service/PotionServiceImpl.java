package com.am.webapp.service;

import com.am.webapp.entity.Potion;

import java.util.List;

public interface PotionServiceImpl {

    public List<Potion> findAll() ;

    public Potion findById(Integer id) ;

    public void insert(Potion potion) ;

    public void update(Potion potion) ;

    public void deleteById(Integer id) ;
}
