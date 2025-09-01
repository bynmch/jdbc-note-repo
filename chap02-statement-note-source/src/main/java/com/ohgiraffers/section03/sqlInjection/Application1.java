package com.ohgiraffers.section03.sqlInjection;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import static com.ohgiraffers.common.JDBCTemplate.close;
import static com.ohgiraffers.common.JDBCTemplate.getConnection;

public class Application1 {
    private static String empId = "200";
    private static String empName = "' OR 1=1 AND EMP_ID = '200";

    public static void main(String[] args) {
        Connection con = getConnection();
        Statement stmt = null;
        ResultSet rset = null;

        String query = "SELECT * FROM EMPLOYEE WHERE EMP_ID = '" + empId + "' AND EMP_NAME = '" + empName + "'";

        System.out.println("query: " + query);

        try {
            stmt = con.createStatement();
            rset = stmt.executeQuery(query);

            if (rset.next()) {
                System.out.println(empId + "사번 " + rset.getString("EMP_NAME") + " 조회 완료!");
            } else {
                System.out.println("해당 사원이 없습니다.");
            }


        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            close(rset);
            close(stmt);
            close(con);
        }


    }
}
/* 필기.
 *  해킹 공격
 *  ''를 쿼리문에 넣었을 때 생길 수 있는 해킹 공격
 *  sql문을 넣어서 공격하는 것(sqlInjection 공격)
 *  SELECT * FROM EMPLOYEE WHERE EMP_ID = '200' AND EMP_NAME = '' OR 1=1 AND EMP_ID = '200'
 *  200사번선동일 조회 완료!
 *  조건 중 하나만 알아도 정보를 가져올 수 있게 된다.(이름은 조건에 없지만 이름을 알게 됨.)
 *  like, 아이디만 알아도 비밀번호를 알 수 있게된다는 느낌...
* */