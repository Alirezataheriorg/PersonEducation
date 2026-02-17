import mftplus.model.da.HouseDa;
import mftplus.model.entity.House;
import mftplus.model.entity.Person;

import java.time.LocalDate;

public class PersonHouseTest {
    public static void main(String[] args) throws Exception {

//        Person person = Person.builder()
//                .id(1)
//                .name("reza")
//                .family("rezaei")
//                .build();
//
        HouseDa houseDa = new HouseDa();
        System.out.println(houseDa.findByZip(12345345));
//        houseDa.delete(12);
//
//        House house = House.builder()
//                .id(9)
//                .address("Shariati St, No. 50")
//                .state("Tehran os")
//                .city("Omid abad")
//                .no(50)
//                .zip(15987456)
//                .unit(7)
//                .area(160.5f)
//                .room(5)
//                .parking(true)
//                .buyDate(LocalDate.of(2021, 5, 15))
//                .owner(person)
//                .build();
//
//        houseDa.update(house);




//        Person person = Person.builder().id(1).name("ali").family("rezaii").build();
//        Person person1 = Person.builder().id(2).name("amir").family("ghadimi").build();
//        Person person2 = Person.builder().id(3).name("ehsan").family("rezamanesh").build();
//        Person person3 = Person.builder().id(4).name("omid").family("mohamadi").build();
//
//        PersonDa personDa = new PersonDa();
//        personDa.save(person);
//        personDa.save(person1);
//        personDa.save(person2);
//        personDa.save(person3);

    }
}
