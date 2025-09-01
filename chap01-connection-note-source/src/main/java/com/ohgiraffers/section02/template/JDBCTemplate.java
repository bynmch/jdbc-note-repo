package com.ohgiraffers.section02.template;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class JDBCTemplate {
    public static Connection getConnection() {
        Connection con = null;
        Properties prop = new Properties();

        try {
            prop.load(new FileReader("src/main/java/com/ohgiraffers/section01/connection/jdbc-config.properties"));

            String driver = prop.getProperty("driver");
            String url = prop.getProperty("url");
            String user = prop.getProperty("user");
            String password = prop.getProperty("password");

            Class.forName(driver);  //동적 메모리 할당
            con = DriverManager.getConnection(url, user, password);

        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        /* 설명. getConnection()내에서 Connection 객체를 반환하면 안 됨
         *  (main 로직에서 오버로딩한 메소드를 통해 원하는 시점에 객체를 반환하도록 한다.)
         *  */

        return con;
    }

    public static void close(Connection con) {
        try {
            if(con != null) con.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
/* 필기.
 *  엄청나게 많은 클래스...
 *  하나의 클래스로 합치면 안될까...
 *  JDBC관련 코드를 이 클래스로 합친다.
 *  메인 로직을 깔끔한 코드로 만들기 위함
 *  Connection 객체를 사용하지 않았는데도 닫으면 안되지..
 *  main로직에서 사용 후 닫아야 한다.
 *  닫아 주는 메소드를 따로 만들어 준다.(예외처리까지)
 *  properties -> xml -> yml (환경설정파일)
* */