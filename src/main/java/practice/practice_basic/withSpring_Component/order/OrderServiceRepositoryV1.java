package practice.practice_basic.withSpring_Component.order;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;


public class OrderServiceRepositoryV1 implements OrderServiceRepository {

    private final Map<Long, Order> store = new HashMap<>();

    @Override
    public void saveOrder(Order order) {
        store.put(order.getMemberId(), order);
    }

    @Override
    public Order searchOrder(Order order) {
        return store.get(order.getMemberId());
    }
}
