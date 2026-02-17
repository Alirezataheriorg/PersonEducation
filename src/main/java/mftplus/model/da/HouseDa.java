package mftplus.model.da;

import mftplus.model.entity.House;
import mftplus.model.mapper.HouseMapper;
import mftplus.model.utils.ConnectionProvider;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class HouseDa implements AutoCloseable{
    private Connection connection;
    private PreparedStatement preparedStatement;
    private final HouseMapper houseMapper = new HouseMapper();

    public void save(House house) throws Exception {
        connection = ConnectionProvider.getInstance().getConnection(); // connect to DB  ==> oracle by dbcs(lib)
        house.setId(ConnectionProvider.getInstance().getNextId("HOUSE_SEQ")); // GET NEXT ID  BY NEXTVAL  => SEQ
        preparedStatement = connection.prepareStatement(
                "INSERT INTO HOUSE (ID,ADDRESS,STATE,CITY,NO,ZIP,UNIT,AREA,ROOM,PARKING,BUYDATE,OWNER_ID) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)"
        );
        preparedStatement.setInt(1, house.getId());
        preparedStatement.setString(2, house.getAddress());
        preparedStatement.setString(3, house.getState());
        preparedStatement.setString(4, house.getCity());
        preparedStatement.setInt(5, house.getNo());
        preparedStatement.setInt(6, house.getZip());
        preparedStatement.setInt(7, house.getUnit());
        preparedStatement.setFloat(8, house.getArea());
        preparedStatement.setInt(9, house.getRoom());
        preparedStatement.setInt(10,house.isParking() ? 1 : 0);
        preparedStatement.setDate(11, Date.valueOf(house.getBuyDate()));
        preparedStatement.setInt(12, house.getOwner().getId());
        preparedStatement.execute();
    }

    public void update(House house) throws Exception {
        connection = ConnectionProvider.getInstance().getConnection();
        preparedStatement = connection.prepareStatement(
                "UPDATE HOUSE SET ADDRESS =?, STATE =?, CITY =?,NO =?, ZIP =?, UNIT =?, AREA =?, ROOM=?,PARKING =?, BUYDATE =?, OWNER_ID =? WHERE ID =?"
        );
        preparedStatement.setString(1, house.getAddress());
        preparedStatement.setString(2, house.getState());
        preparedStatement.setString(3, house.getCity());
        preparedStatement.setInt(4, house.getNo());
        preparedStatement.setInt(5, house.getZip());
        preparedStatement.setInt(6, house.getUnit());
        preparedStatement.setFloat(7, house.getArea());
        preparedStatement.setInt(8, house.getRoom());
        preparedStatement.setInt(9, house.isParking() ? 1 : 0);
        preparedStatement.setDate(10, Date.valueOf(house.getBuyDate()));
        preparedStatement.setInt(11, house.getOwner().getId());
        preparedStatement.setInt(12, house.getId());
        preparedStatement.execute();
    }

    public void delete(int id) throws Exception {
        connection = ConnectionProvider.getInstance().getConnection();
        preparedStatement = connection.prepareStatement(
                "DELETE FROM HOUSE WHERE ID = ?"
        );
        preparedStatement.setInt(1, id);
        preparedStatement.execute();
    }

    public House findById(int id) throws Exception {
        connection = ConnectionProvider.getInstance().getConnection();
        preparedStatement = connection.prepareStatement(
                "SELECT * FROM HOUSE WHERE ID = ?"
        );
        preparedStatement.setInt(1, id);
        ResultSet resultSet = preparedStatement.executeQuery();
        House house = null;
        if (resultSet.next()) {
            house = houseMapper.recordToDocument(resultSet);
        }
        return house;
    }

    public List<House> findAll() throws Exception {
        connection = ConnectionProvider.getInstance().getConnection();
        preparedStatement = connection.prepareStatement(
                "SELECT * FROM HOUSE"
        );
        ResultSet resultSet = preparedStatement.executeQuery();
        List<House> houseList = new ArrayList<House>();

        while (resultSet.next()) { // تا زمانی که row داریم  تو ادامه بده
            House house = houseMapper.recordToDocument(resultSet);
            houseList.add(house);
        }
        return houseList; // return list house  / list empty
    }

//    public House findByAddress(String address) throws Exception {
//        connection = ConnectionProvider.getInstance().getConnection();
//        preparedStatement = connection.prepareStatement(
//                "SELECT * FROM HOUSE WHERE UPPER(STATE) = UPPER(?) AND UPPER(CITY) = UPPER(?) AND ZIP = ? AND UNIT = ? "
//        );
//        ResultSet resultSet = preparedStatement.executeQuery();
//        House house = null;
//        if (resultSet.next()) {
//            house = houseMapper.recordToDocument(resultSet);
//        }
//        return house;
//    }


    public House findByZip(int zip) throws Exception {
        connection = ConnectionProvider.getInstance().getConnection();
        preparedStatement = connection.prepareStatement(
                "SELECT * FROM HOUSE_REPORT WHERE HOUSE_ZIP = ?"
        );
        preparedStatement.setInt(1, zip);
        ResultSet resultSet = preparedStatement.executeQuery();
        House house = null;
        if (resultSet.next()) {
            house = houseMapper.recordToDocument(resultSet);
        }
        return house;
    }



    



    @Override
    public void close() throws Exception {
        preparedStatement.close();
        connection.close();
    }
}
