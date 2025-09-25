package practice.practice_basic.withJava.order;

public interface OrderServiceRepository {

    void saveOrder(Order order);

    Order searchOrder(Order order);

}
