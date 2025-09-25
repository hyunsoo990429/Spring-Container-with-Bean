package practice.practice_basic.withJavaTest.discount;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import practice.practice_basic.withJava.discount.DiscountPolicy;
import practice.practice_basic.withJava.discount.FixDiscountPolicy;
import practice.practice_basic.withJava.discount.RateDiscountPolicy;
import practice.practice_basic.withJava.member.Grade;
import practice.practice_basic.withJava.member.Member;

public class DiscountServiceTest {

    Member test_user1 = new Member(1L, "test_user1", Grade.VIP);
    Member test_user2 = new Member(2L, "test_user2", Grade.BASIC);


    @Test
    @DisplayName("고정할인 테스트")
    void fixDiscount(){
        DiscountPolicy discountPolicy = new FixDiscountPolicy();
        int discountAmount1 = discountPolicy.discount(test_user1, 10000);
        int discountAmount2 = discountPolicy.discount(test_user2, 10000);


        Assertions.assertThat(discountAmount1).isEqualTo(1000);
        Assertions.assertThat(discountAmount2).isEqualTo(0);

    }

    @Test
    @DisplayName("비율할인 테스트")
    void rateDiscount(){
        DiscountPolicy discountPolicy = new RateDiscountPolicy();
        int discountAmount1 = discountPolicy.discount(test_user1, 20000);
        int discountAmount2 = discountPolicy.discount(test_user2, 20000);


        Assertions.assertThat(discountAmount1).isEqualTo(2000);
        Assertions.assertThat(discountAmount2).isEqualTo(0);
    }
}
