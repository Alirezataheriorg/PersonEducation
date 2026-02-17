package mftplus.model.mapper;

import mftplus.model.entity.EducationDocument;
import mftplus.model.entity.Gender;
import mftplus.model.entity.MarriageStatus;
import mftplus.model.entity.Person;
import java.sql.ResultSet;
import java.sql.SQLException;

public class EducationDocumentMapper {
    public EducationDocument recordToDocument(ResultSet resultSet) throws SQLException {
        Person person = Person
                .builder()
                .id(resultSet.getInt("ID"))
                .name(resultSet.getString("NAME"))
                .family(resultSet.getString("FAMILY"))
                .gender(Gender.valueOf(resultSet.getString("GENDER")))
                .birthDate(resultSet.getDate("BIRTH_DATE").toLocalDate())
                .marriageStatus(MarriageStatus.valueOf(resultSet.getString("MARRIAGE_STATUS")))
                .idCard(resultSet.getBoolean("ID_CARD"))
                .build();

        return EducationDocument
                .builder()
                .id(resultSet.getInt("EDU_ID"))
                .institution(resultSet.getString("EDU_INSITUTION"))
                .grade(resultSet.getString("EDU_GRADE"))
                .average(resultSet.getFloat("EDU_AVERAGE"))
                .graduationDate(resultSet.getDate("EDU_GRADUATIONDATE").toLocalDate())
                .owner(person)
                .build();
    }
}
