package practice.practice_basic.withSpring_Component.discount;

import org.springframework.stereotype.Component;
import practice.practice_basic.withSpring_Component.member.Grade;
import practice.practice_basic.withSpring_Component.member.Member;

@Component
public class FixDiscountPolicy implements DiscountPolicy {

    private final int discountAmount = 1000;

    @Override
    public int discount(Member member, int price) {
        if (member.getGrade() == Grade.VIP){
            return discountAmount;
        }

        return 0;
    }
}
