package mftplus.model.mapper;

import mftplus.model.entity.House;
import mftplus.model.entity.Person;

import java.sql.ResultSet;
import java.sql.SQLException;


public class HouseMapper {


    public House recordToDocument(ResultSet resultSet) throws SQLException {
        Person person =
                Person
                        .builder()
                        .id(resultSet.getInt("PERSON_ID"))
                        .name(resultSet.getString("PERSON_NAME"))
                        .family(resultSet.getString("PERSON_FAMILY"))
                        .build();

        return   House.builder()
                .id(resultSet.getInt("HOUSE_ID"))
                .address(resultSet.getString("HOUSE_ADDRESS"))
                .state(resultSet.getString("HOUSE_STATE"))
                .city(resultSet.getString("HOUSE_CITY"))
                .zip(resultSet.getInt("HOUSE_ZIP"))
                .unit(resultSet.getInt("HOUSE_UNIT"))
                .area(resultSet.getFloat("HOUSE_AREA"))
                .room(resultSet.getInt("HOUSE_ROOM"))
                .parking(resultSet.getBoolean("HOUSE_PARKING"))
                .buyDate(resultSet.getDate("HOUSE_BUYDATE").toLocalDate())
                .owner(person).build();
    }
}
