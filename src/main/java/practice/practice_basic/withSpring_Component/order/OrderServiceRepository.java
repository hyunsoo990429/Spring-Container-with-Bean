package practice.practice_basic.withSpring_Component.order;

public interface OrderServiceRepository {

    void saveOrder(Order order);

    Order searchOrder(Order order);

}
