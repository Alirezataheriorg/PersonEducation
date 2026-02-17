package mftplus.model.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Data
@SuperBuilder

public class House {

    private int id;
    private String address;
    private String state;
    private String city;
    private int no;
    private int zip;
    private int unit;
    private float area;
    private int room;
    private boolean parking;
    private LocalDate buyDate;
    private Person owner;

}
