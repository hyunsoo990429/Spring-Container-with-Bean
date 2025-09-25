package practice.practice_basic.withSpring_Configuration.order;

public interface OrderService {

    Order createOrder(Long memberId, String itemName, int itemPrice);
}
