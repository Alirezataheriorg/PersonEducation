package mftplus.controller;

import lombok.Getter;
import mftplus.model.bl.EducationDocumentBl;
import mftplus.model.bl.PersonBl;
import mftplus.model.entity.EducationDocument;
import mftplus.model.entity.Person;

import java.time.LocalDate;
import java.util.List;

public class EducationDocumentController {

    @Getter
    private final static EducationDocumentController instance = new EducationDocumentController();

    private EducationDocumentController() {

    }

    public String save(String institution , String grade, float average , LocalDate graduationDate , Person owner){
        try {
            EducationDocument educationDocument = EducationDocument.builder().institution(institution).grade(grade).average(average).graduationDate(graduationDate).owner(owner).build();
            EducationDocumentBl.getInstance().save(educationDocument);
            return "Info :  Education Document has been saved";
        }catch (Exception e){
            return "Error : " + e.getMessage();
        }
    }

    public String update(int id, String institution , String grade, float average , LocalDate graduationDate , Person owner) {
        try {
            EducationDocument educationDocument = EducationDocument.builder().institution(institution).grade(grade).average(average).graduationDate(graduationDate).owner(owner).build();
            EducationDocumentBl.getInstance().save(educationDocument);
            return "Info :  Education Document has been Edited";
        } catch (Exception e) {
            return "Error : " + e.getMessage();
        }
    }

    public String delete(int id){
        try {
            EducationDocumentBl.getInstance().delete(id);
            return "Info : Education Document has been deleted";
        }catch (Exception e){
            return "Error : " + e.getMessage();
        }
    }


    public Person findById(EducationDocument educationDocument){
        try {
            return EducationDocumentBl.getInstance().findByInstitutionAndGrade(educationDocument).getOwner();
        }catch (Exception e){
            System.out.println("Error : " + e.getMessage());
            return null;
        }
    }

    public List<EducationDocument> findAll() {
        try{
            return EducationDocumentBl.getInstance().findAll();
        }catch (Exception e){
            System.out.println("Error : "+e.getMessage());
            return null;
        }
    }
}
