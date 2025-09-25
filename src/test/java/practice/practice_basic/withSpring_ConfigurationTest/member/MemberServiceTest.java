package practice.practice_basic.withSpring_ConfigurationTest.member;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.test.annotation.DirtiesContext;
import practice.practice_basic.withSpring_Configuration.ManualAppConfig;
import practice.practice_basic.withSpring_Configuration.member.Grade;
import practice.practice_basic.withSpring_Configuration.member.Member;
import practice.practice_basic.withSpring_Configuration.member.MemberRepository;
import practice.practice_basic.withSpring_Configuration.member.MemberService;


public class MemberServiceTest {

    ApplicationContext ac = new AnnotationConfigApplicationContext(ManualAppConfig.class);


    Member test_user1 = new Member(1L, "test_user1", Grade.VIP);

    @Test
    @DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
    @DisplayName("회원 등록 테스트")
    void register(){
        MemberService memberService = ac.getBean(MemberService.class);
        MemberRepository memberRepository = ac.getBean(MemberRepository.class);
        memberService.register(test_user1);
        int count = memberRepository.count();
        Assertions.assertThat(count).isEqualTo(1);
    }

    @Test
    @DisplayName("id값으로 회원 정보 찾기 테스트")
    void findById(){
        MemberService memberService = ac.getBean(MemberService.class);

        memberService.register(test_user1);
        Member findById1 = memberService.findById(1L);
        Assertions.assertThat(test_user1).isEqualTo(findById1);
    }
}
