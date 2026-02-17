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

public class Person {
    private int id;
    private String name;
    private String family;
    private Gender gender;
    private LocalDate birthDate;
    private MarriageStatus marriageStatus;
    private boolean idCard;
}
