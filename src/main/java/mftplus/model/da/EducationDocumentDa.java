package mftplus.model.da;

import mftplus.model.entity.EducationDocument;
import mftplus.model.entity.Person;
import mftplus.model.mapper.EducationDocumentMapper;
import mftplus.model.utils.ConnectionProvider;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class EducationDocumentDa implements AutoCloseable{
    private Connection connection;
    private PreparedStatement preparedStatement;
    private final EducationDocumentMapper educationDocumentMapper = new EducationDocumentMapper();

    public void save(EducationDocument educationDocument) throws Exception{
        connection = ConnectionProvider.getInstance().getConnection();
        educationDocument.setId(ConnectionProvider.getInstance().getNextId("EDU_DOC_SEQ"));
        preparedStatement = connection.prepareStatement(

                "INSERT INTO EDUCATION_DOCUMENT (ID,INSTITUTION,GRADE,AVERAGE,GRADUATIONDATE,OWNER_ID) VALUES (?,?,?,?,?,?)"
        );
        preparedStatement.setInt(1, educationDocument.getId());
        preparedStatement.setString(2, educationDocument.getInstitution());
        preparedStatement.setString(3, educationDocument.getGrade());
        preparedStatement.setFloat(4, educationDocument.getAverage());
        preparedStatement.setDate(5, Date.valueOf(educationDocument.getGraduationDate()));
        preparedStatement.setInt(6, educationDocument.getOwner().getId());
        preparedStatement.execute();
    }

    public void update(EducationDocument educationDocument) throws Exception{
        connection = ConnectionProvider.getInstance().getConnection();
        preparedStatement = connection.prepareStatement(
                "UPDATE EDUCATION_DOCUMENT SET INSTITUTION =?,GRADE =?,AVERAGE =?,GRADUATIONDATE =?,OWNER_ID =? WHERE ID =?"
        );
        preparedStatement.setString(1, educationDocument.getInstitution());
        preparedStatement.setString(2, educationDocument.getGrade());
        preparedStatement.setFloat(3, educationDocument.getAverage());
        preparedStatement.setDate(4, Date.valueOf(educationDocument.getGraduationDate()));
        preparedStatement.setInt(5, educationDocument.getOwner().getId());
        preparedStatement.setInt(6, educationDocument.getId());
        preparedStatement.execute();
    }

    public void delete(int id) throws Exception{
        connection = ConnectionProvider.getInstance().getConnection();
        preparedStatement = connection.prepareStatement(
                "DELETE FROM EDUCATION_DOCUMENT WHERE ID =?"
        );
        preparedStatement.setInt(1,id);
        preparedStatement.execute();
    }

    public List<EducationDocument> findAll() throws Exception{
        connection = ConnectionProvider.getInstance().getConnection();
        preparedStatement = connection.prepareStatement(
                "SELECT * FROM EDU_REPORT ORDER BY EDU_ID asc"
        );
        ResultSet resultSet = preparedStatement.executeQuery();
        List<EducationDocument> educationDocumentList = new ArrayList<>();

        while (resultSet.next()){
            EducationDocument educationDocument = educationDocumentMapper.recordToDocument(resultSet);
            educationDocumentList.add(educationDocument);
        }
        return educationDocumentList;
    }

    public EducationDocument findById(int id) throws Exception{
        connection = ConnectionProvider.getInstance().getConnection();
        preparedStatement = connection.prepareStatement(
                "SELECT * FROM EDU_REPORT WHERE EDU_ID =?"
        );
        preparedStatement.setInt(1,id);
        ResultSet resultSet = preparedStatement.executeQuery();
        EducationDocument educationDocument = null;
        if(resultSet.next()){
            educationDocument = educationDocumentMapper.recordToDocument(resultSet);
        }
        return educationDocument;
    }

    public EducationDocument findByInstitutionAndGrade(EducationDocument educationDocument) throws Exception{
        connection = ConnectionProvider.getInstance().getConnection();
        Person eduOwner = educationDocument.getOwner();
        preparedStatement = connection.prepareStatement(
                "SELECT * FROM EDU_REPORT WHERE PERSON_NAME = ? AND PERSON_FAMILY = ? AND UPPER(TRIM(EDU_INSITUTION)) = UPPER(TRIM(?)) AND UPPER(TRIM(EDU_GRADE)) = UPPER(TRIM(?))"
        );
        preparedStatement.setString(1, eduOwner.getName());
        preparedStatement.setString(2, eduOwner.getFamily());
        preparedStatement.setString(3, educationDocument.getInstitution());
        preparedStatement.setString(4, educationDocument.getGrade());
        ResultSet resultSet = preparedStatement.executeQuery();
        EducationDocument educationDocumentResult = null;
        if (resultSet.next()){
            educationDocumentResult = educationDocumentMapper.recordToDocument(resultSet);
        }
        return educationDocumentResult;

    }

    public List<EducationDocument> findByInstitutionAndGrade(String institution, String grade) throws Exception{
        connection = ConnectionProvider.getInstance().getConnection();
        preparedStatement = connection.prepareStatement(
                "SELECT * FROM EDUCATION_REPORT WHERE UPPER(TRIM(INSTITUTION)) = UPPER(TRIM(?))"
        );
        preparedStatement.setString(1, institution);
        ResultSet resultSet = preparedStatement.executeQuery();
        List<EducationDocument> educationDocumentList = new ArrayList<>();
        while (resultSet.next()){
            EducationDocument educationDocument = educationDocumentMapper.recordToDocument(resultSet);
            educationDocumentList.add(educationDocument);
        }
        return educationDocumentList;
    }

    public List<EducationDocument> findByGrade(String grade) throws Exception{
        connection = ConnectionProvider.getInstance().getConnection();
        preparedStatement = connection.prepareStatement(
                "SELECT * FROM EDUCATION_REPORT WHERE UPPER(TRIM(GRADE)) = UPPER(TRIM(?))"
        );
        preparedStatement.setString(1, grade);
        ResultSet resultSet = preparedStatement.executeQuery();
        List<EducationDocument> educationDocumentList = new ArrayList<>();
        while (resultSet.next()){
            EducationDocument educationDocument = educationDocumentMapper.recordToDocument(resultSet);
            educationDocumentList.add(educationDocument);
        }
        return educationDocumentList;
    }

    public List<EducationDocument> findByOwnerId(int id) throws Exception{
        connection = ConnectionProvider.getInstance().getConnection();
        preparedStatement = connection.prepareStatement(
                "SELECT * FROM EDUCATION_REPORT WHERE PERSON_ID = ?"
        );
        preparedStatement.setInt(1, id);
        ResultSet resultSet = preparedStatement.executeQuery();
        List<EducationDocument> educationDocumentList = new ArrayList<>();
        while (resultSet.next()){
            EducationDocument educationDocument = educationDocumentMapper.recordToDocument(resultSet);
            educationDocumentList.add(educationDocument);
        }
        return educationDocumentList;
    }

    @Override
    public void close() throws Exception {
        preparedStatement.close();
        connection.close();
    }
}
