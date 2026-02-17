package mftplus.model.utils;

import lombok.Getter;
import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.*;

public class ConnectionProvider {
    //    Singleton
    private final static BasicDataSource BASIC_DATA_SOURCE = new BasicDataSource();

    @Getter
    private final static ConnectionProvider instance = new ConnectionProvider();

    private ConnectionProvider() {
//        System.out.println("Connection Provider Created");
        BASIC_DATA_SOURCE.setDriverClassName("oracle.jdbc.driver.OracleDriver");
        BASIC_DATA_SOURCE.setUrl("jdbc:oracle:thin:@localhost:1521:XE");
        BASIC_DATA_SOURCE.setUsername("mft");
        BASIC_DATA_SOURCE.setPassword("mft123");
        BASIC_DATA_SOURCE.setMinIdle(5);
        BASIC_DATA_SOURCE.setMaxTotal(20);
    }

    public Connection getConnection() throws Exception {
        return BASIC_DATA_SOURCE.getConnection();
    }


//    // Oracle DB
//    public Connection getConnection() throws Exception {
//        System.out.println("getConnection() Called");
//        Class.forName("oracle.jdbc.OracleDriver");
//        return DriverManager.getConnection(
//                "jdbc:oracle:thin:@localhost:1521:xe",
//                "mft",
//                "mft123"
//        );
//    }

    // H2 DB
//    public Connection getConnection() throws Exception {
//        System.out.println("getConnection() Called");
//        Class.forName("org.h2.Driver");
//        return DriverManager.getConnection(
//                "jdbc:h2:./db/mft_db;DB_CLOSE_DELAY=-1;AUTO_SERVER=TRUE;MODE=ORACLE",
//                "sa",
//                ""
//        );
//    }

    public int getNextId(String sequenceName) throws Exception {
        Connection connection = getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement("SELECT "+sequenceName+".NEXTVAL FROM DUAL");
        ResultSet resultSet = preparedStatement.executeQuery();
        resultSet.next();
        return resultSet.getInt("NEXTVAL");
    }
}
