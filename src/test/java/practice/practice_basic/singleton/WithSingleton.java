package practice.practice_basic.singleton;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import practice.practice_basic.withSpring_Configuration.ManualAppConfig;
import practice.practice_basic.withSpring_Configuration.discount.DiscountPolicy;
import practice.practice_basic.withSpring_Configuration.discount.FixDiscountPolicy;
import practice.practice_basic.withSpring_Configuration.member.MemberRepository;
import practice.practice_basic.withSpring_Configuration.member.MemberRepositoryV1;
import practice.practice_basic.withSpring_Configuration.member.MemberService;
import practice.practice_basic.withSpring_Configuration.member.MemberServiceV1;
import practice.practice_basic.withSpring_Configuration.order.OrderService;
import practice.practice_basic.withSpring_Configuration.order.OrderServiceV1;

public class WithSingleton {

    //Configuration 사용
    ApplicationContext ac = new AnnotationConfigApplicationContext(ManualAppConfig.class);

    @Test
    @DisplayName("싱글톤 빈은 몇 번을 호출해도 단일 객체")
    void isSingleton(){
        MemberServiceV1 memberServiceV1 = ac.getBean(MemberServiceV1.class);
        MemberServiceV1 memberServiceV2 = ac.getBean(MemberServiceV1.class);
        MemberServiceV1 memberServiceV3 = ac.getBean(MemberServiceV1.class);

        System.out.println(memberServiceV1);
        System.out.println(memberServiceV2);
        System.out.println(memberServiceV3);
    }
}
