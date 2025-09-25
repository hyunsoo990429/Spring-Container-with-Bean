package practice.practice_basic.withSpring_Configuration.discount;

import practice.practice_basic.withSpring_Configuration.member.Member;

public interface DiscountPolicy {

    int discount(Member member, int price);
}
