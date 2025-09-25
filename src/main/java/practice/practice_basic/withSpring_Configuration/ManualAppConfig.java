package practice.practice_basic.withSpring_Configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import practice.practice_basic.withSpring_Configuration.discount.DiscountPolicy;
import practice.practice_basic.withSpring_Configuration.discount.FixDiscountPolicy;
import practice.practice_basic.withSpring_Configuration.member.MemberRepository;
import practice.practice_basic.withSpring_Configuration.member.MemberRepositoryV1;
import practice.practice_basic.withSpring_Configuration.member.MemberService;
import practice.practice_basic.withSpring_Configuration.member.MemberServiceV1;
import practice.practice_basic.withSpring_Configuration.order.OrderService;
import practice.practice_basic.withSpring_Configuration.order.OrderServiceV1;

@Configuration
public class ManualAppConfig {

    @Bean
    public MemberService memberService(){
        return new MemberServiceV1(memberRepository());
    }

    @Bean
    public OrderService orderService(){
        return new OrderServiceV1(memberRepository(), discountPolicy());
    }

    @Bean
    public MemberRepository memberRepository(){
        return new MemberRepositoryV1();
    }

    @Bean
    public DiscountPolicy discountPolicy(){
        return new FixDiscountPolicy();
        //return new RateDiscountPolicy();
    }
}
