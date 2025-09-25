package practice.practice_basic.singleton;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import practice.practice_basic.withJava.AppConfig;
import practice.practice_basic.withSpring_Configuration.ManualAppConfig;
import practice.practice_basic.withSpring_Configuration.member.MemberRepository;
import practice.practice_basic.withSpring_Configuration.member.MemberServiceV1;
import practice.practice_basic.withSpring_Configuration.order.OrderServiceV1;

public class HowConfigurationMakeSingleton {

    ApplicationContext ac = new AnnotationConfigApplicationContext(ManualAppConfig.class);
    ApplicationContext ac2 = new AnnotationConfigApplicationContext(AppConfig.class);

    @Test
    @DisplayName("Configuration 내부에서 CGLIB의 사용 확인")
    void usingCglib(){
        MemberServiceV1 memberService = ac.getBean(MemberServiceV1.class);
        OrderServiceV1 orderService = ac.getBean(OrderServiceV1.class);

        ManualAppConfig bean = ac.getBean(ManualAppConfig.class);

        MemberRepository memberRepository1 = memberService.getMemberRepository();
        MemberRepository memberRepository2 = orderService.getMemberRepository();

        System.out.println("CGLIB 사용 확인");
        System.out.println("ManualAppConfig : " + bean.getClass());
        Assertions.assertThat(memberRepository1).isSameAs(memberRepository2);
    }

    @Test
    @DisplayName("Configuration 없이 순수 자바코드 테스트")
    void unUsingCglib(){
        AppConfig bean = ac2.getBean(AppConfig.class);
        System.out.println("CGLIB 사용x 순수 객체 확인");
        System.out.println("AppConfig : " + bean.getClass());

    }
}
