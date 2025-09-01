package com.ohgiraffers.section02.prepared;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import static com.ohgiraffers.common.JDBCTemplate.close;
import static com.ohgiraffers.common.JDBCTemplate.getConnection;

public class Application1 {

    public static void main(String[] args) {
        Connection con = getConnection();

        PreparedStatement pstmt = null;
        ResultSet rset = null;

        try {
            pstmt = con.prepareStatement("SELECT EMP_ID, EMP_NAME FROM EMPLOYEE");  //stmt와 달리 쿼리를 가지고 객체를 생성
            rset = pstmt.executeQuery();        //주어진 쿼리를 보내고, 결과를 rset객체에 담는다.

            while (rset.next()) {
                System.out.println(rset.getString("EMP_ID") + "사번의 " + rset.getString("EMP_NAME") + "사원");
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            close(rset);
            close(pstmt);       //PreparedStatement 는 Statement의 자식 클래스 이기 때문에 다형성에 의해 기존 close()를 사용할 수 있다.
            close(con);
        }
    }
}
