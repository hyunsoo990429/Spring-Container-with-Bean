package practice.practice_basic.withSpring_Configuration.order;

import practice.practice_basic.withSpring_Configuration.discount.DiscountPolicy;
import practice.practice_basic.withSpring_Configuration.member.Member;
import practice.practice_basic.withSpring_Configuration.member.MemberRepository;

public class OrderServiceV1 implements OrderService {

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

    //Cglib 사용 확인용 테스트 메서드
    public MemberRepository getMemberRepository(){
        return userDatabase;
    }
}
