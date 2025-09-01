package com.ohgiraffers.section01.statement;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import static com.ohgiraffers.common.JDBCTemplate.close;
import static com.ohgiraffers.common.JDBCTemplate.getConnection;

public class Application1 {

    public static void main(String[] args) {
        Connection con = getConnection();
        System.out.println("con = " + con);         //DB와 연동 확인(닫는 것도 잊지 말자 close())

        Statement stmt = null;                      //SQL 및 쿼리 실행 결과를 싣고 DBMS를 오가는 트럭같은 개념
        ResultSet rset = null;                      //쿼리(SELECT)의 결과(JAVA의 타입)

        try {
            stmt = con.createStatement();

//              매번 바뀌는 부분
//            rset = stmt.executeQuery("SELECT * FROM EMPLOYEE");     //다중 행이 들어있을 것 (조회 결과를 가져옴)
//            /* 설명. 다중 행 조회 결과를 반복하며 추출 */
//            while(rset.next()){
//
//                /* 설명. 반복문 안에서 단일 행을 하나 하나 컬럼별로 꺼내 쓴다. */
//                System.out.println(rset.getString("EMP_NAME") + ", " + rset.getInt("SALARY"));
//            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {

            /* 설명. 코드의 줄 수를 줄이고 가독성을 높이기 위해 모듈화 */
            close(rset);
            close(stmt);
            close(con);
            //오버로딩으로 하나의 메소드만 쓰는 듯한 느낌...
        }

    }
}
/* 필기.
 *  getConnection()은 길을 연다고 생각하자.
 *  트럭 = stmt
 *  DB의 데이터와 java의 데이터 타입을 매핑하는 각각 메소드를 사용할 필요가 있다... (get~())
 *  닫으려면 너무 많은 코드를 main에 작성해야 함.
 *  전부 모듈화해서 JDBCTemplate으로 ㄱㄱ
 *  Connection ~ close()까지 하나의 트랜잭션
* */