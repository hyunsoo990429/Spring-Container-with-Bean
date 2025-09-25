package practice.practice_basic.withJava.order;

import practice.practice_basic.withJava.discount.DiscountPolicy;
import practice.practice_basic.withJava.discount.FixDiscountPolicy;
import practice.practice_basic.withJava.member.Member;
import practice.practice_basic.withJava.member.MemberRepository;
import practice.practice_basic.withJava.member.MemberRepositoryV1;

public class OrderServiceV1 implements OrderService{

    //private final OrderServiceRepository orderDatabase = new OrderServiceRepositoryV1();
    //private final MemberRepository userDatabase = new MemberRepositoryV1();
    //private final DiscountPolicy discountPolicy = new FixDiscountPolicy();

    private final MemberRepository userDatabase;
    private final DiscountPolicy discountPolicy;

    public OrderServiceV1(MemberRepository userDatabase, DiscountPolicy discountPolicy) {
        this.userDatabase = userDatabase;
        this.discountPolicy = discountPolicy;
    }

    @Override
    public Order createOrder(Long memberId, String itemName, int itemPrice) {
        Member member = userDatabase.searchId(memberId);
        int discountPrice = discountPolicy.discount(member, itemPrice);

        return new Order(memberId, itemName, itemPrice,discountPrice);
    }
}
