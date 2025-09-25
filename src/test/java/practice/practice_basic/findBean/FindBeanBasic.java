package practice.practice_basic.findBean;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.NoSuchBeanDefinitionException;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import practice.practice_basic.withSpring_Component.AutoAppConfig;
import practice.practice_basic.withSpring_Component.member.MemberService;
import practice.practice_basic.withSpring_Component.member.MemberServiceV1;

public class FindBeanBasic {

    //ComponentScan 사용
    AnnotationConfigApplicationContext ac = new AnnotationConfigApplicationContext(AutoAppConfig.class);

    @Test
    @DisplayName("빈 이름으로 조회")
    void findBeanByName(){
        MemberService memberService = ac.getBean("memberServiceV1", MemberService.class);
        Assertions.assertThat(memberService).isInstanceOf(MemberService.class);
    }

    @Test
    @DisplayName("이름 없이 빈 타입으로 조회")
    void findBeanByOnlyType(){
        MemberService memberService = ac.getBean(MemberService.class);
        Assertions.assertThat(memberService).isInstanceOf(MemberService.class);

    }

    @Test
    @DisplayName("틀린 빈 이름으로 조회")
    void findBeanByLongName(){
        org.junit.jupiter.api.Assertions.assertThrows(NoSuchBeanDefinitionException.class,
                () -> ac.getBean("wrongName",MemberService.class));

        System.out.println("NoSuchBeanDefinitionException!");
    }

    @Test
    @DisplayName("하위 타입으로 조회")
    void findBeanByImplType(){
        MemberServiceV1 memberService = ac.getBean(MemberServiceV1.class);
        Assertions.assertThat(memberService).isInstanceOf(MemberServiceV1.class);
        System.out.println("구체 타입 조회는 권장하지 않습니다!");
    }
}
