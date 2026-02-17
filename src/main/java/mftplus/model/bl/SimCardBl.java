package mftplus.model.bl;

import lombok.Getter;
import mftplus.model.da.SimCardDa;
import mftplus.model.entity.SimCard;

import java.util.List;

public class SimCardBl implements BusinessLogic<SimCard, Integer> {
    @Getter
    private final static SimCardBl instance = new SimCardBl();

    private SimCardBl() {
    }

    @Override
    public SimCard save(SimCard simCard) throws Exception {
        try(SimCardDa simCardDa = new SimCardDa()){
            if(simCardDa.findByNumber(simCard.getSimNumber()) != null){
                throw new Exception("Duplicate SimCard Number !!!");
            }
            simCardDa.save(simCard);
        }
    }

    @Override
    public SimCard update(SimCard simCard) throws Exception {
        try(SimCardDa simCardDa = new SimCardDa()){
            if(simCardDa.findById(simCard.getId()) == null){
                throw new Exception("SimCard With Id = " + simCard.getId() + "Not Exists !!!");
            }

            if(simCardDa.findByNumber(simCard.getSimNumber()) != null){
                throw new Exception("Duplicate SimCard Number !!!");
            }
            simCardDa.update(simCard);
        }


    }

    @Override
    public SimCard delete(Integer id) throws Exception {
        try(SimCardDa simCardDa = new SimCardDa()){
            if(simCardDa.findById(id) == null){
                throw new Exception("SimCard With Id = " + id + "Not Exists !!!");
            }
            simCardDa.delete(id);
        }


    }

    @Override
    public List<SimCard> findAll() throws Exception {
        try(SimCardDa simCardDa = new SimCardDa()){
            return simCardDa.findAll();
        }
    }

    @Override
    public SimCard findById(Integer id) throws Exception {
        try(SimCardDa simCardDa = new SimCardDa()){
            return simCardDa.findById(id);
        }
    }

    public SimCard findByNumber(String number) throws Exception{
        try(SimCardDa simCardDa = new SimCardDa()){
            return simCardDa.findByNumber(number);
        }
    }
}
