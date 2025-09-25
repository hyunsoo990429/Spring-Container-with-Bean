package practice.practice_basic.withSpring_ComponentTest.order;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import practice.practice_basic.withSpring_Component.AutoAppConfig;
import practice.practice_basic.withSpring_Component.member.Grade;
import practice.practice_basic.withSpring_Component.member.Member;
import practice.practice_basic.withSpring_Component.member.MemberService;
import practice.practice_basic.withSpring_Component.order.Order;
import practice.practice_basic.withSpring_Component.order.OrderService;


public class OrderServiceTest {

    ApplicationContext ac = new AnnotationConfigApplicationContext(AutoAppConfig.class);


    Member test_user1 = new Member(1L, "test_user1", Grade.VIP);
    Member test_user2 = new Member(2L, "test_user2", Grade.BASIC);

    @Test
    @DisplayName("주문 생성 테스트")
    void createOrder(){
        MemberService memberService = ac.getBean(MemberService.class);
        OrderService orderService = ac.getBean(OrderService.class);

        long id = 2L;
        memberService.register(test_user2);
        Order test_order = orderService.createOrder(id, "item2", 10000);
        System.out.println("test_order = " + test_order);
    }


}
