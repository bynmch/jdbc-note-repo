package com.ohgiraffers.section01.insert;

import java.sql.Connection;

import static com.ohgiraffers.common.JDBCTemplate.*;

/* 설명. Service 계층은 Connection 객체 생성 및 소멸(하나의 트랜잭션 단위) 및 비즈니스 로직, 트랜잭션 처리(commit/rollback)를 담당 */
public class MenuService {
    public void registMenu(Menu menu) {
        Connection con = getConnection();

        MenuRepository repository = new MenuRepository();
        int result = repository.insertMenu(menu, con);
//        int result = repository.updateMenu(menu, con); //2개 이상이 되는 dml작업이 존재할 때 트랜잭션이 실패할 때
                                                        //자동 커밋이라면 정합성의 오류가 날 수 있다.

        /* 설명. DML작업은 기본적으로 트랜잭션당 하나의 DML 작업이더라도 성공/실패에 대한 로직 작성 */
        if(result == 1) {
            /* 설명. insert 성공 시 commit */
            commit(con);
        } else {
            /* 설명. insert 실패 시 rollback */
            rollback(con);
        }
        close(con);
    }
}
/* 필기.
 *  서비스계층에 있는 메소드하나가 트랜잭션(or비즈니스로직)하나를 처리한다.
 *  repo or dao(data access object)
* */