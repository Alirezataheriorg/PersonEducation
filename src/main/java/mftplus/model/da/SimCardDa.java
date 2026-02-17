package mftplus.model.da;

import mftplus.model.entity.SimCard;
import mftplus.model.mapper.SimCardMapper;
import mftplus.model.utils.ConnectionProvider;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class SimCardDa implements AutoCloseable {
    private Connection connection;
    private PreparedStatement preparedStatement;
    private final SimCardMapper simCardMapper = new SimCardMapper();

    public void save(SimCard simCard) throws Exception {
        connection = ConnectionProvider.getInstance().getConnection();
        simCard.setId(ConnectionProvider.getInstance().getNextId("SIM_SEQ"));
        preparedStatement = connection.prepareStatement(
                "INSERT INTO SIM_CARDS (ID,SIM_NUMBER,OWNER_ID) VALUES (?,?,?)"
        );
        preparedStatement.setInt(1, simCard.getId());
        preparedStatement.setString(2, simCard.getSimNumber());
        preparedStatement.setInt(3, simCard.getOwner().getId());
        preparedStatement.execute();
    }

    public void update(SimCard simCard) throws Exception {
        connection = ConnectionProvider.getInstance().getConnection();
        preparedStatement = connection.prepareStatement(
                "UPDATE SIM_CARDS SET SIM_NUMBER=?,OWNER_ID=? WHERE ID=?"
        );
        preparedStatement.setString(1, simCard.getSimNumber());
        preparedStatement.setInt(2, simCard.getOwner().getId());
        preparedStatement.setInt(3, simCard.getId());
        preparedStatement.execute();
    }

    public void delete(int id) throws Exception {
        connection = ConnectionProvider.getInstance().getConnection();
        preparedStatement = connection.prepareStatement(
                "DELETE FROM SIM_CARDS WHERE ID=?"
        );
        preparedStatement.setInt(1, id);
        preparedStatement.execute();
    }

    public List<SimCard> findAll() throws Exception {
        connection = ConnectionProvider.getInstance().getConnection();
        preparedStatement = connection.prepareStatement(
                "SELECT * FROM SIM_REPORT"
        );
        ResultSet resultSet = preparedStatement.executeQuery();

        List<SimCard> simCardList = new ArrayList<>();

        while (resultSet.next()) {
            SimCard simCard = simCardMapper.recordToSimCard(resultSet);
            simCardList.add(simCard);
        }
        return simCardList;
    }

    public SimCard findById(int id) throws Exception {
        connection = ConnectionProvider.getInstance().getConnection();
        preparedStatement = connection.prepareStatement(
                "SELECT * FROM SIM_REPORT WHERE SIM_ID=?"
        );
        preparedStatement.setInt(1, id);
        ResultSet resultSet = preparedStatement.executeQuery();
        SimCard simCard = null;
        if (resultSet.next()) {
            simCard = simCardMapper.recordToSimCard(resultSet);
        }
        return simCard;
    }

    public SimCard findByNumber(String number) throws Exception {
        connection = ConnectionProvider.getInstance().getConnection();
        preparedStatement = connection.prepareStatement(
                "SELECT * FROM SIM_REPORT WHERE SIM_NUMBER=?"
        );
        preparedStatement.setString(1, number);
        ResultSet resultSet = preparedStatement.executeQuery();

        SimCard simCard = null;

        if (resultSet.next()) {
            simCard = simCardMapper.recordToSimCard(resultSet);
        }
        return simCard;
    }


    @Override
    public void close() throws Exception {
//        System.out.println("Close");
        preparedStatement.close();
        connection.close();
    }
}
