package mftplus.model.mapper;

import mftplus.model.entity.Gender;
import mftplus.model.entity.MarriageStatus;
import mftplus.model.entity.Person;

import java.sql.ResultSet;
import java.sql.SQLException;

public class PersonMapper {
    public Person recordToPerson(ResultSet resultSet) throws SQLException {
        return Person
                .builder()
                .id(resultSet.getInt("ID"))
                .name(resultSet.getString("NAME"))
                .family(resultSet.getString("FAMILY"))
                .gender(Gender.valueOf(resultSet.getString("GENDER")))
                .birthDate(resultSet.getDate("BIRTH_DATE").toLocalDate())
                .marriageStatus(MarriageStatus.valueOf(resultSet.getString("MARRIAGE_STATUS")))
                .idCard(resultSet.getBoolean("ID_CARD"))
                .build();
    }
}
