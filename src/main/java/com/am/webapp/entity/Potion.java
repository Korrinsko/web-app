package com.am.webapp.entity;

import lombok.Data;

@Data
public class Potion {
    private Integer id;
    private String name;
    private String effect;
    private String rarity;
    private Integer price;
}