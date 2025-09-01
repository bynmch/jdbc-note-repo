package com.ohgiraffers.section03.sqlInjection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import static com.ohgiraffers.common.JDBCTemplate.close;
import static com.ohgiraffers.common.JDBCTemplate.getConnection;

public class Application2 {
    private static String empId = "200";
    private static String empName = "' OR 1=1 AND EMP_ID = '200";

    public static void main(String[] args) throws SQLException {
        Connection con = getConnection();
        PreparedStatement pstmt = null;
        ResultSet rset = null;

        /* 설명.
         *  아래 SQL과 같이 PreparedStatement 를 활용하면 placeholder(?)로 입력되는 값에 single quotation이
         *  있다면, single quotation을 하나 더 이어 붙이고 입력 받으 전체 내용에도 양 옆에 single quotation을 붙여준다.
         *  이를 통해 SQL Injection 공격을 막아낼 수 있다.
         * 
         *  SELECT * FROM EMPLOYEE WHERE EMP_ID = '200' AND EMP_NAME = ''' OR 1=1 AND EMP_ID = ''200'
        * */
        
        try {
            pstmt = con.prepareStatement("SELECT * FROM EMPLOYEE WHERE EMP_ID = ? AND EMP_NAME = ?");
            pstmt.setString(1, empId);
            pstmt.setString(2, empName);

            rset = pstmt.executeQuery();
        if (rset.next()) {
            System.out.println(empId + "사번 " + rset.getString("EMP_NAME") + " 조회 완료!");
        } else {
            System.out.println("해당 사원이 없습니다.");
        }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            close(rset);
            close(pstmt);
            close(con);
        }
    }
}
/* 필기.
 *  자바에서 setString을 하면 들어갈 문자에 ''을 붙여서 보낸다.
* */