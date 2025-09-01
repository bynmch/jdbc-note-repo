package com.ohgiraffers.section01.insert;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import static com.ohgiraffers.common.JDBCTemplate.close;
import static com.ohgiraffers.common.JDBCTemplate.getConnection;

public class Application1 {

    public static void main(String[] args) {

        Connection con = getConnection();
        PreparedStatement pstmt = null;

        /* 설명.
         *  DML(insert, update, delete) 작업 시에는 반환 결과가 int값이 된다.(ResultSet 없다)
         *  그리고 조회에서는 executeQuery(), DML에서는 executeUpdate()를 사용한다.
        * */

        int result = 0;

        String query
                = "INSERT INTO TBL_MENU\n"
                + "(MENU_NAME, MENU_PRICE, CATEGORY_CODE, ORDERABLE_STATUS)\n"
                + "VALUES\n"
                + "(?, ?, ?, ?)"
                ;

        try {
            pstmt = con.prepareStatement(query);
            pstmt.setString(1, "커피맛식혜");
            pstmt.setInt(2, 2000);
            pstmt.setInt(3, 6);
            pstmt.setString(4, "Y"); //입력하는 값들은 사용자의 입력값으로 가정.

            result = pstmt.executeUpdate();

            if (result > 0) {
                System.out.println("insert 결과: " + result + "개의 행이 추가됨.");

                /* 설명. JDBCTemplate에서 수동 커밋 설정 이후... */
                con.commit();   //수동 커밋
            } else {
                System.out.println("insert 실패!");

                con.rollback(); //수동 롤백
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            close(pstmt);
            close(con);
        }
    }
}
/* 필기.
 *  조회와 조회가 아닌 것들로 구분하기 시작
 *  조회가 아니라면 int 형 값 반환
 *  JDBC에서 con.AutoCommit(false)로 만들어 놓고,,,,
 *  close()를 안했을 때 commit이 안되어있다.(= 하나의 트랜잭션이 커밋되지 않는다.)
* */