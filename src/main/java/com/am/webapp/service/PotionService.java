package com.am.webapp.service;

import com.am.webapp.entity.Potion;
import com.am.webapp.mapper.PotionMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PotionService implements PotionServiceImpl{

    @Autowired
    private PotionMapper potionMapper;

    public List<Potion> findAll() {
        return potionMapper.findAll();
    }

    public Potion findById(Integer id) {
        return potionMapper.findById(id);
    }

    public void insert(Potion potion) {
        potionMapper.insert(potion);
    }

    public void update(Potion potion) {
        potionMapper.update(potion);
    }

    public void deleteById(Integer id) {
        potionMapper.deleteById(id);
    }
}