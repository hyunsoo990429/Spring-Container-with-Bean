package practice.practice_basic.withJava.discount;

import practice.practice_basic.withJava.member.Member;

public interface DiscountPolicy {

    int discount(Member member, int price);
}
