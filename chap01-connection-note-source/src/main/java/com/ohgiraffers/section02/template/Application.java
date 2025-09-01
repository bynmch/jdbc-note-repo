package com.ohgiraffers.section02.template;

import java.sql.Connection;

import static com.ohgiraffers.section02.template.JDBCTemplate.close;
import static com.ohgiraffers.section02.template.JDBCTemplate.getConnection;

public class Application {

    public static void main(String[] args) {

        /* 설명. main 로직에서 Connection 객체가 필요한 순간에 한 줄 코딩으로 받아내기 */
//        Connection con = JDBCTemplate.getConnection();
        Connection con = getConnection();
        System.out.println("con = " + con);

        /* 설명. Connection 객체를 활용한 구문(SQL문을 통해 DB와의 CRUD) */
//        JDBCTemplate.close(con);
        close(con);


    }
}
/* 필기.
 *  Connection 객체를 만드는 코드를 main 로직에서 작성하지 않고
 *  Connection 객체를 만드는 템플릿 클래스를 따로 만들어 main 로직을 깔끔하게 작성
 *  Connection 객체를 만드는 클래스를 따로 만들면 파일이나 경로 등만 템플릿을 부품처럼 생각할 수 있음.
 *  메소드명까지 임포트 가능.(static메소드의 경우 클래스명을 생략가능)
 *  db와 연동할 수 있는 길을 만드는 것이 Connection 객체라면, 실제 다니는 객체는 SQL문....
* */