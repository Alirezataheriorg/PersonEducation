import mftplus.model.da.HouseDa;
import mftplus.model.entity.House;
import mftplus.model.entity.Person;

import java.time.LocalDate;

public class PersonSimCardTest {
    public static void main(String[] args) throws Exception {
//        System.out.println(PersonController.getInstance().findAll());
//        System.out.println(SimCardController.getInstance().findAll());

//        System.out.println(ListToJson.ListJSon(EducationDocumentController.getInstance().findAll()));

//        Person person = Person.builder().id(2).name("ali").family("ahmadi").build();
//        EducationDocument educationDocument = EducationDocument.builder().id(1).institution("Amirkabir University").grade("Bachelor").average(16.80f).graduationDate(Date.valueOf("2019-07-10").toLocalDate()).owner(person).build();
//        EducationDocumentDa educationDocumentDa = new EducationDocumentDa();
//        System.out.println(educationDocumentDa.findByInstitutionAndGrade(educationDocument));


        Person person = Person.builder().id(1).name("ali").family("ahmadi").build();
//        EducationDocument educationDocument = EducationDocument.builder().id(1).institution("Amirkabiri University").grade("Bacheloro").average(16.10f).graduationDate(Date.valueOf("2013-07-10").toLocalDate()).owner(person).build();
////        EducationDocumentBl.getInstance().save(educationDocument);
//
//        EducationDocumentBl.getInstance().update(educationDocument);

//        EducationDocumentBl.getInstance().delete(1);
//        System.out.println(ListToJson.ListJSon(EducationDocumentController.getInstance().findAll()));

        HouseDa houseDa = new HouseDa();
        House house = House.builder()
                .id(1)
                .address("Valiasr St, No. 34")
                .state("Tehran")
                .city("qods")
                .no(3)
                .zip(1598745612)
                .unit(10)
                .area(120.5f)
                .room(3)
                .parking(true)
                .buyDate(LocalDate.of(2022, 5, 10))
                .owner(person).build();
        houseDa.save(house);


//        try {
//            String name = "mohsen";
//            String family = "mohseni";
//            // Save
//
//            Person person = Person.builder().id(2).name("reza").family("rezaii").build();
//            PersonBl.getInstance().save(person);
//            System.out.println("Person has been saved");
//        }catch (Exception e){
//            System.err.println(e.getMessage());
//        }

//        SimCard simCard = SimCard.builder().simNumber("091456").owner(person).build();
//        SimCardBl.getInstance().save(simCard);
//        System.out.println("SimCard has been saved");

//        System.out.println(SimCardBl.getInstance().findAll());
    }
}

