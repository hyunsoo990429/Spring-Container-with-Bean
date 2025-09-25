package practice.practice_basic.withJavaTest.order;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import practice.practice_basic.withJava.AppConfig;
import practice.practice_basic.withJava.member.Grade;
import practice.practice_basic.withJava.member.Member;
import practice.practice_basic.withJava.member.MemberService;
import practice.practice_basic.withJava.member.MemberServiceV1;
import practice.practice_basic.withJava.order.Order;
import practice.practice_basic.withJava.order.OrderService;
import practice.practice_basic.withJava.order.OrderServiceV1;

public class OrderServiceTest {

    //역할-책임 분리 전
    //OrderService orderService = new OrderServiceV1();
    //MemberService memberService = new MemberServiceV1();

    //역할-책임 분리 후
    AppConfig appConfig = new AppConfig();
    MemberService memberService = appConfig.memberService();
    OrderService orderService = appConfig.orderService();

    Member test_user1 = new Member(1L, "test_user1", Grade.VIP);
    Member test_user2 = new Member(2L, "test_user2", Grade.BASIC);

    @Test
    @DisplayName("주문 생성 테스트")
    void createOrder(){
        long id = 2L;
        memberService.register(test_user2);
        Order test_order = orderService.createOrder(id, "item2", 10000);
        System.out.println("test_order = " + test_order);
    }


}
