package practice.practice_basic.withSpring_Component.order;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import practice.practice_basic.withSpring_Component.discount.DiscountPolicy;
import practice.practice_basic.withSpring_Component.member.Member;
import practice.practice_basic.withSpring_Component.member.MemberRepository;

@Component
public class OrderServiceV1 implements OrderService {

    //private final OrderServiceRepository orderDatabase = new OrderServiceRepositoryV1();
    //private final MemberRepository userDatabase = new MemberRepositoryV1();
    //private final DiscountPolicy discountPolicy = new FixDiscountPolicy();

    private final MemberRepository userDatabase;
    private final DiscountPolicy discountPolicy;

    @Autowired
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
