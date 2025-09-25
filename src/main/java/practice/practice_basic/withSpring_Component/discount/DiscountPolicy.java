package practice.practice_basic.withSpring_Component.discount;

import practice.practice_basic.withSpring_Component.member.Member;

public interface DiscountPolicy {

    int discount(Member member, int price);
}
