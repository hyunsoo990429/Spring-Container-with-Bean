package practice.practice_basic.withSpring_Component.order;

public interface OrderService {

    Order createOrder(Long memberId, String itemName, int itemPrice);
}
