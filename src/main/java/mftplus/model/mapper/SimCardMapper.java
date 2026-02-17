package mftplus.model.mapper;

import mftplus.model.entity.Person;
import mftplus.model.entity.SimCard;

import java.sql.ResultSet;
import java.sql.SQLException;

public class SimCardMapper {
    public SimCard recordToSimCard(ResultSet resultSet) throws SQLException {
        Person person =
                Person
                        .builder()
                        .id(resultSet.getInt("PERSON_ID"))
                        .name(resultSet.getString("PERSON_NAME"))
                        .family(resultSet.getString("PERSON_FAMILY"))
                        .build();

        return SimCard
                .builder()
                .id(resultSet.getInt("SIM_ID"))
                .simNumber(resultSet.getString("SIM_NUMBER"))
                .owner(person)
                .build();
    }
}
