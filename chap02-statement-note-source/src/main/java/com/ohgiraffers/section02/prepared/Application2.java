package com.ohgiraffers.section02.prepared;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import static com.ohgiraffers.common.JDBCTemplate.close;
import static com.ohgiraffers.common.JDBCTemplate.getConnection;

public class Application2 {

    public static void main(String[] args) {

        Connection con = getConnection();

        PreparedStatement pstmt = null;
        ResultSet rset = null;

        Scanner sc = new Scanner(System.in);
        System.out.print("조회할 사번을 입력하세요: ");        //parameterIndex: 1
        String empId = sc.nextLine();

        System.out.print("퇴사 여부까지 입력하세요: ");        //parameterIndex: 2
        String entYn = sc.nextLine();

        try {
            pstmt = con.prepareStatement("select * from employee where emp_id = ? and ent_yn = ?");
            
            /* 설명. ?인 placeholder의 위치별 들어갈 값들은 setter를 이용해 채워준다. */
            pstmt.setString(1, empId);
            pstmt.setString(2, entYn);
            
            rset = pstmt.executeQuery();
            
            if (rset.next()) {
                System.out.println("입력하신 " + empId + "번 사원은 " 
                        + rset.getString("EMP_NAME") + "이고, 월급은 " 
                        + rset.getInt("SALARY") + "입니다.");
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
 * placeholder(?)의 사용 목적
 *  1. 가독성 증가(하나의 문자열)
 *  2. 전처리 가능(보안쪽내용)
 *  3. Statement 대비 속도 향상
 *
 * pstmt를 사용하면 쿼리문을 db서버에 보낼 때 db서버에서 수행하는 parsing과 트리 쌓기, optimizer까지 해석해서 보내주기 때문에 속도가 빠르다.
* */