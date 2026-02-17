package mftplus.controller;

import lombok.Getter;
import mftplus.model.bl.SimCardBl;
import mftplus.model.entity.SimCard;

import java.util.List;

public class SimCardController {

    @Getter
    private final static SimCardController instance = new SimCardController();

    private SimCardController() {

    }

    public List<SimCard> findAll(){
        try {
            return SimCardBl.getInstance().findAll();
        }catch (Exception e) {
            System.out.println("Error : " + e.getMessage());
            return null;
        }
    }
}
