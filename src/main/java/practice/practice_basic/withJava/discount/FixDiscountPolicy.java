package practice.practice_basic.withJava.discount;

import practice.practice_basic.withJava.member.Grade;
import practice.practice_basic.withJava.member.Member;

public class FixDiscountPolicy implements DiscountPolicy{

    private final int discountAmount = 1000;

    @Override
    public int discount(Member member, int price) {
        if (member.getGrade() == Grade.VIP){
            return discountAmount;
        }

        return 0;
    }
}
