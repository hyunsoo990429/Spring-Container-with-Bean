package practice.practice_basic.withJavaTest.member;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import practice.practice_basic.withJava.AppConfig;
import practice.practice_basic.withJava.member.*;

public class MemberServiceTest {

    //역할-책임 분리 전
    //MemberService service = new MemberServiceV1();
    //MemberRepository repository = new MemberRepositoryV1();

    //역할-책임 분리 후
    AppConfig appConfig = new AppConfig();
    MemberService memberService = appConfig.memberService();
    MemberRepository memberRepository = appConfig.memberRepository();

    Member test_user1 = new Member(1L, "test_user1", Grade.VIP);

    @Test
    @DisplayName("회원 등록 테스트")
    void register(){
        memberService.register(test_user1);
        int count = memberRepository.count();
        Assertions.assertThat(count).isEqualTo(1);
    }

    @Test
    @DisplayName("id값으로 회원 정보 찾기 테스트")
    void findById(){
        memberService.register(test_user1);

        Member findById1 = memberService.findById(1L);
        Assertions.assertThat(test_user1).isEqualTo(findById1);
    }
}
