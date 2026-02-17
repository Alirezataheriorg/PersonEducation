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

public class EducationDocument {
    private int id;
    private String institution;
    private String grade;
    private float average;
    private LocalDate graduationDate;
    private Person owner;
}
