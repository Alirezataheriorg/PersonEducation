package mftplus.model.bl;

import lombok.Getter;
import mftplus.model.entity.House;

import java.util.Collections;
import java.util.List;

public class HouseBl implements BusinessLogic<House, Integer>{

    @Getter
    public static final HouseBl instance = new HouseBl();

    private HouseBl() {  // constructor => private  ====>  new !=

    }

    @Override
    public House save(House house) throws Exception {
        return house;
    }

    @Override
    public House update(House house) throws Exception {
        return house;
    }

    @Override
    public House delete(Integer id) throws Exception {
        return null;
    }

    @Override
    public List<House> findAll() throws Exception {
        return Collections.emptyList();
    }

    @Override
    public House findById(Integer id) throws Exception {
        return null;
    }
}
