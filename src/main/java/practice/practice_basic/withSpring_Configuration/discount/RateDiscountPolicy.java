package practice.practice_basic.withSpring_Configuration.discount;

import practice.practice_basic.withSpring_Configuration.member.Grade;
import practice.practice_basic.withSpring_Configuration.member.Member;

public class RateDiscountPolicy implements DiscountPolicy {

    private int discountAmount = 10;

    @Override
    public int discount(Member member, int price) {
        if(member.getGrade() == Grade.VIP){
            return price * discountAmount / 100;
        }

        return 0;
    }
}
