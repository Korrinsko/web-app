package com.am.webapp.mapper;

import com.am.webapp.entity.Potion;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface PotionMapper {

    @Select("select id, name, effect, rarity, price from potions order by id")
    List<Potion> findAll();

    @Select("select id, name, effect, rarity, price from potions where id = #{id}")
    Potion findById(Integer id);

    @Insert("insert into potions(name, effect, rarity, price) " +
            "values(#{name}, #{effect}, #{rarity}, #{price})")
    void insert(Potion potion);

    @Update("update potions set " +
            "name = #{name}, " +
            "effect = #{effect}, " +
            "rarity = #{rarity}, " +
            "price = #{price} " +
            "where id = #{id}")
    void update(Potion potion);

    @Delete("delete from potions where id = #{id}")
    void deleteById(Integer id);
}