package mftplus.model.bl;

import lombok.Getter;
import mftplus.model.da.EducationDocumentDa;
import mftplus.model.entity.EducationDocument;

import java.util.List;

public class EducationDocumentBl implements BusinessLogic<EducationDocument , Integer>{

    @Getter
    private final static EducationDocumentBl instance = new EducationDocumentBl();

    private EducationDocumentBl() {

    }

    @Override
    public EducationDocument save(EducationDocument educationDocument) throws Exception {
        try(EducationDocumentDa educationDocumentDa = new EducationDocumentDa()){
            if (educationDocumentDa.findByInstitutionAndGrade(educationDocument) == null) {
                educationDocumentDa.save(educationDocument);
                return educationDocument;
            }else {
                throw new Exception("Error : Duplicate User and Education Document");
            }
        }
    }

    @Override
    public EducationDocument update(EducationDocument educationDocument) throws Exception {
        try(EducationDocumentDa educationDocumentDa = new EducationDocumentDa()){
            if (educationDocumentDa.findById(educationDocument.getId()) != null) {
                throw new Exception("Error : No such Education Document With Id =" + educationDocument.getId() + " Found");
            }
            EducationDocument dupRes = educationDocumentDa.findByInstitutionAndGrade(educationDocument);
            if (dupRes != null) {
                    throw new Exception("Error : Duplicate User and Education Document on Another Document");
            }

            educationDocumentDa.update(educationDocument);
            return educationDocument;
        }

    }

    @Override
    public EducationDocument delete(Integer id) throws Exception {
        try(EducationDocumentDa educationDocumentDa = new EducationDocumentDa()){
            EducationDocument educationDocument = educationDocumentDa.findById(id);
            if (educationDocument != null) {
                educationDocumentDa.delete(id);
                return educationDocument;
            }else {
                throw new Exception("Error : No such Education Document with Id =" + id + " Found");
            }

        }
    }

    @Override
    public List<EducationDocument> findAll() throws Exception {
        try(EducationDocumentDa educationDocumentDa = new EducationDocumentDa()){
            return educationDocumentDa.findAll();
        }
    }

    @Override
    public EducationDocument findById(Integer id) throws Exception {
        try(EducationDocumentDa educationDocumentDa = new EducationDocumentDa()){
            return educationDocumentDa.findById(id);
        }
    }

    public EducationDocument findByInstitutionAndGrade(EducationDocument educationDocument) throws Exception {
        try(EducationDocumentDa educationDocumentDa = new EducationDocumentDa()){
            return educationDocumentDa.findByInstitutionAndGrade(educationDocument);
        }
    }

}
