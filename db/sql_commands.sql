create table persons
(
    id     number primary key,
    name   nvarchar2(20),
    family nvarchar2(20)
);
create sequence person_seq start with 1 increment by 1;

create table education_documnet (
    id number primary key ,
    institution nvarchar2(30),
    grade nvarchar2(20),
    average number(4,2),
    graduationdate date,
    owner_id number ,

    foreign key (owner_id) references persons(id)
);

create sequence edu_doc_seq start with 1 increment by 1;

create view edu_report as

select persons.id                        as person_id,
       persons.name                      as person_name,
       persons.family                    as person_family,
       education_document.id             as edu_id,
       education_document.institution    as edu_insitution,
       education_document.grade          as edu_grade,
       education_document.average        as edu_average,
       education_document.graduationdate as edu_graduationdate

from persons
         inner join EDUCATION_DOCUMENT on education_document.owner_id = persons.id;

create table sim_cards
(
    id         number primary key,
    sim_number nvarchar2(20) unique ,
    owner_id number,

    foreign key (owner_id) references persons(id)
);

-- TRUNCATE TABLE HOUSE;

create sequence sim_seq start with 1 increment by 1;

create table house (
                       id number primary key,
                       address nvarchar2(255),
                       state nvarchar2(30),
                       city nvarchar2(30),
                       no number ,
                       zip number unique ,
                       unit number(4),
                       area number(7,2),
                       room number,
                       parking number(1),
                       buydate date,
                       owner_id number,

     foreign key (owner_id) references persons(id)
);

create sequence house_seq start with 1 increment by 1;

create view house_report as
select persons.id        as  person_id,
       persons.name      as  person_name,
       persons.family    as  person_family,
       house.id          as  house_id,
       house.address     as  house_address,
       house.state       as  house_state,
       house.city        as  house_city,
       house.no          as  house_no,
       house.zip         as  house_zip,
       house.unit        as  house_unit,
       house.area        as  house_area,
       house.room        as  house_room,
       house.parking     as  house_parking,
       house.buydate     as  house_buydate

from persons inner join house on persons.id = house.owner_id;




-- select persons.id           as person_id,
--        persons.name         as person_name,
--        persons.family       as person_family,
--        sim_cards.id         as sim_id,
--        sim_cards.sim_number as sim_number
-- from persons
--          full outer join sim_cards on sim_cards.owner_id=persons.id
-- where persons.id is null or sim_cards.id is null;


create view sim_report as

select persons.id            as person_id,
       persons.name          as person_name,
       persons.family        as person_family,
       sim_cards.id          as sim_id,
       sim_cards.sim_number  as sim_number

from persons
         inner join sim_cards on sim_cards.owner_id = persons.id;


