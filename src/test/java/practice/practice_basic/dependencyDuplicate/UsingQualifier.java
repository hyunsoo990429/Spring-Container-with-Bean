package practice.practice_basic.dependencyDuplicate;


import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import practice.practice_basic.withJava.discount.DiscountPolicy;
import practice.practice_basic.withJava.member.Member;
import practice.practice_basic.withJava.order.Order;
import practice.practice_basic.withJava.order.OrderService;

public class UsingQualifier {

    ApplicationContext ac = new AnnotationConfigApplicationContext(TestConfig.class);

    @Test
    void beanName() {
        OrderServiceTest orderServiceTest = ac.getBean(OrderServiceTest.class);
        DiscountPolicy discountPolicy = orderServiceTest.discountPolicy;
        Assertions.assertThat(discountPolicy).isInstanceOf(FixDiscountPolicy.class);

    }


    @ComponentScan
    static class TestConfig {

    }

    @Component
    static class OrderServiceTest implements OrderService {


        private final DiscountPolicy discountPolicy;


        //빈의 실제 이름을 입력
        @Autowired
        OrderServiceTest(@Qualifier("fixDiscount") DiscountPolicy discountPolicy) {
            this.discountPolicy = discountPolicy;
        }

        @Override
        public Order createOrder(Long memberId, String itemName, int itemPrice) {
            return null;
        }

        public DiscountPolicy getDiscountPolicy() {
            return discountPolicy;
        }
    }


    @Component
    @Qualifier("fixDiscount")
    static class FixDiscountPolicy implements DiscountPolicy {

        @Override
        public int discount(Member member, int price) {
            return 0;
        }


    }

    @Component
    @Qualifier("rateDiscount")
    static class RateDiscountPolicy implements DiscountPolicy {

        @Override
        public int discount(Member member, int price) {
            return 0;
        }


    }

}
