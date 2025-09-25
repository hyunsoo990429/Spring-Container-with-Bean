package practice.practice_basic.withJava.order;

public interface OrderService {

    Order createOrder(Long memberId, String itemName, int itemPrice);
}
