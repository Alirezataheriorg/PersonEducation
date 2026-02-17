package mftplus.model.bl;

import lombok.Getter;
import mftplus.model.da.PersonDa;
import mftplus.model.entity.Person;

import java.util.List;

public class PersonBl implements BusinessLogic<Person, Integer>{
    @Getter
    private final static PersonBl  instance = new PersonBl();

    private PersonBl() {
    }

    @Override
    public Person save(Person person) throws Exception {
        try (PersonDa personDa = new PersonDa()) {
            if (personDa.findById(person.getId()) == null) {
                personDa.save(person);
                return person;
            } else {
                throw new Exception("Duplicate Person ID !!!");
            }
        }
    }

    @Override
    public Person update(Person person) throws Exception {
        try (PersonDa personDa = new PersonDa()) {
            if (personDa.findById(person.getId()) != null) {
                personDa.update(person);
                return person;
            } else {
                throw new Exception("Person with ID = " + person.getId() + " Not Found !!!");
            }
        }
    }

    @Override
    public Person delete(Integer id) throws Exception {
        try (PersonDa personDa = new PersonDa()) {
            Person person = personDa.findById(id);
            if (person != null) {
                personDa.delete(id);
                return person;
            } else {
                throw new Exception("Person with ID = " + id + " Not Found !!!");
            }
        }
    }

    @Override
    public List<Person> findAll() throws Exception {
        try (PersonDa personDa = new PersonDa()) {
            return personDa.findAll();
        }
    }

    @Override
    public Person findById(Integer id) throws Exception {
        try (PersonDa personDa = new PersonDa()) {
            return personDa.findById(id);
        }
    }

    public List<Person> findByNameAndFamily(String name, String family) throws Exception {
        try (PersonDa personDa = new PersonDa()) {
            return personDa.findByNameAndFamily(name, family);
        }
    }
}
