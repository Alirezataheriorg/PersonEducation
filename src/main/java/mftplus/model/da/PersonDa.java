package mftplus.model.da;

import mftplus.model.mapper.PersonMapper;
import mftplus.model.utils.ConnectionProvider;
import mftplus.model.entity.Person;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class PersonDa implements AutoCloseable {
    private final PersonMapper personMapper = new PersonMapper();
    private Connection connection;
    private PreparedStatement preparedStatement;

    public void save(Person person) throws Exception {
        connection = ConnectionProvider.getInstance().getConnection();
        person.setId(ConnectionProvider.getInstance().getNextId("PERSON_SEQ"));

        preparedStatement = connection.prepareStatement(
                "INSERT INTO PERSONS (ID,NAME,FAMILY,GENDER,BIRTH_DATE,MARRIAGE_STATUS,ID_CARD) " +
                        "VALUES(?,?,?,?,?,?,?)"
        );
        preparedStatement.setInt(1, person.getId());
        preparedStatement.setString(2, person.getName());
        preparedStatement.setString(3, person.getFamily());
        preparedStatement.setString(4, person.getGender().name());
        preparedStatement.setDate(5, Date.valueOf(person.getBirthDate()));
        preparedStatement.setString(6, person.getMarriageStatus().name());
        preparedStatement.setBoolean(7, person.isIdCard());
        preparedStatement.execute();
    }

    public void update(Person person) throws Exception {
        connection = ConnectionProvider.getInstance().getConnection();
        preparedStatement = connection.prepareStatement(
                "UPDATE PERSONS SET NAME=?,FAMILY=?,GENDER=?,BIRTH_DATE=?,MARRIAGE_STATUS=?,ID_CARD=? WHERE ID=?"
        );
        preparedStatement.setString(1, person.getName());
        preparedStatement.setString(2, person.getFamily());
        preparedStatement.setString(3, person.getGender().name());
        preparedStatement.setDate(4, Date.valueOf(person.getBirthDate()));
        preparedStatement.setString(5, person.getMarriageStatus().name());
        preparedStatement.setBoolean(6, person.isIdCard());
        preparedStatement.setInt(7, person.getId());
        preparedStatement.execute();
    }

    public void delete(int id) throws Exception {
        connection = ConnectionProvider.getInstance().getConnection();
        preparedStatement = connection.prepareStatement(
                "DELETE FROM PERSONS WHERE ID=?"
        );
        preparedStatement.setInt(1, id);
        preparedStatement.execute();
    }

    public List<Person> findAll() throws Exception {
        connection = ConnectionProvider.getInstance().getConnection();
        preparedStatement = connection.prepareStatement(
                "SELECT * FROM PERSONS ORDER BY FAMILY,NAME,ID"
        );
        ResultSet resultset = preparedStatement.executeQuery();
        List<Person> personList = new ArrayList<>();
        while (resultset.next()) {
            Person person = personMapper.recordToPerson(resultset);
            personList.add(person);
        }
        return personList;
    }

    public Person findById(int id) throws Exception {
        connection = ConnectionProvider.getInstance().getConnection();
        preparedStatement = connection.prepareStatement(
                "SELECT * FROM PERSONS WHERE ID=?"
        );
        preparedStatement.setInt(1, id);
        ResultSet resultset = preparedStatement.executeQuery();
        Person person = null;
        if (resultset.next()) {
            person = personMapper.recordToPerson(resultset);
        }
        return person;
    }

    public List<Person> findByNameAndFamily(String name, String family) throws Exception {
        connection = ConnectionProvider.getInstance().getConnection();
        preparedStatement = connection.prepareStatement(
                "SELECT * FROM PERSONS WHERE NAME LIKE ? AND FAMILY LIKE ?"
        );
        preparedStatement.setString(1, name + "%");
        preparedStatement.setString(2, family + "%");
        ResultSet resultset = preparedStatement.executeQuery();
        List<Person> personList = new ArrayList<>();
        while (resultset.next()) {
            Person person = personMapper.recordToPerson(resultset);
            personList.add(person);
        }
        return personList;
    }

    @Override
    public void close() throws Exception {
//        System.out.println("Close");
        preparedStatement.close();
        connection.close();
    }
}
