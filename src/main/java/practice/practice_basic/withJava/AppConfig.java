package practice.practice_basic.withJava;

import practice.practice_basic.withJava.discount.DiscountPolicy;
import practice.practice_basic.withJava.discount.FixDiscountPolicy;
import practice.practice_basic.withJava.member.MemberRepository;
import practice.practice_basic.withJava.member.MemberRepositoryV1;
import practice.practice_basic.withJava.member.MemberService;
import practice.practice_basic.withJava.member.MemberServiceV1;
import practice.practice_basic.withJava.order.OrderService;
import practice.practice_basic.withJava.order.OrderServiceV1;

public class AppConfig {

    public MemberService memberService(){
        return new MemberServiceV1(new MemberRepositoryV1());
    }

    public OrderService orderService(){
        return new OrderServiceV1(new MemberRepositoryV1(), new FixDiscountPolicy());
    }

    public MemberRepository memberRepository(){
        return new MemberRepositoryV1();
    }

    public DiscountPolicy discountPolicy(){
        return new FixDiscountPolicy();
        //return new RateDiscountPolicy();
    }
}
