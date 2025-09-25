package practice.practice_basic.singleton;


import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import practice.practice_basic.withJava.AppConfig;
import practice.practice_basic.withJava.member.MemberService;

public class WithOutSingleton {

    //withJava의 AppConfig사용
    AppConfig appConfig = new AppConfig();

    @Test
    @DisplayName("싱글톤이 없을 경우 여러 개의 객체 생성 가능")
    void createInstance(){
        MemberService memberService1 = appConfig.memberService();
        MemberService memberService2 = appConfig.memberService();
        MemberService memberService3 = appConfig.memberService();

        System.out.println("memberService1 = " + memberService1);
        System.out.println("memberService2 = " + memberService2);
        System.out.println("memberService3 = " + memberService3);
    }
}
