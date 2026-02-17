package mftplus.controller;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import mftplus.model.bl.PersonBl;
import mftplus.model.entity.*;

import java.time.LocalDate;
import java.util.List;

@Slf4j
public class PersonController {
    @Getter
    private final static PersonController instance = new PersonController();

    private PersonController() {
    }

    public Response save(String name, String family, String gender, LocalDate birthDate, MarriageStatus marriageStatus, boolean idCard) {
        try {
            Person person =
                    Person
                            .builder()
                            .name(name)
                            .family(family)
                            .gender(Gender.valueOf(gender))
                            .birthDate(birthDate)
                            .marriageStatus(marriageStatus)
                            .idCard(idCard)
                            .build();

            PersonBl.getInstance().save(person);
            log.info("Person Saved");
            return new Response(ResponseStatus.Success, "Person has been saved", person);
        } catch (Exception e) {
            log.error(e.getMessage());
            return new Response(ResponseStatus.Failure, e.getMessage());
        }
    }

    public Response update(int id, String name, String family, String gender, LocalDate birthDate, MarriageStatus marriageStatus, boolean idCard) {
        try {
            Person person =
                    Person
                            .builder()
                            .id(id)
                            .name(name)
                            .family(family)
                            .gender(Gender.valueOf(gender))
                            .birthDate(birthDate)
                            .marriageStatus(marriageStatus)
                            .idCard(idCard)
                            .build();
            PersonBl.getInstance().update(person);
            return new Response(ResponseStatus.Success, "Person has been updated", person);
        } catch (Exception e) {
            return new Response(ResponseStatus.Failure, e.getMessage());

        }
    }

    public Response delete(int id) {
        try {
            Person person = PersonBl.getInstance().delete(id);
            return new Response(ResponseStatus.Success, "Person has been deleted", person);
        } catch (Exception e) {
            return new Response(ResponseStatus.Failure, e.getMessage());
        }
    }

    public Response findAll() {
        try {
            return new Response(ResponseStatus.Success, "FindAll", PersonBl.getInstance().findAll());
        } catch (Exception e) {
            System.out.println("Error : " + e.getMessage());
            return new Response(ResponseStatus.Failure, e.getMessage());
        }
    }

    public Response findById(int id) {
        try {
            return new Response(ResponseStatus.Success, "FindById : " + id, PersonBl.getInstance().findById(id));
        } catch (Exception e) {
            System.out.println("Error : " + e.getMessage());
            return new Response(ResponseStatus.Failure, e.getMessage());

        }
    }

    public Response findByNameAndFamily(String name, String family) {
        try {
            return new Response(ResponseStatus.Success, "FindByNameAndFamily" + name + " " + family, PersonBl.getInstance().findByNameAndFamily(name, family));
        } catch (Exception e) {
            System.out.println("Error : " + e.getMessage());
            return new Response(ResponseStatus.Failure, e.getMessage());

        }
    }
}
