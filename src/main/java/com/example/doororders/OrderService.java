package com.example.doororders;

import com.example.doororders.Order;
import com.example.doororders.OrderDTO;
import com.example.doororders.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    public List<Order> getAllOrders() {
        return orderRepository.findAllByOrderByCreatedAtDesc();
    }

    public Optional<Order> getOrderById(Long id) {
        return orderRepository.findById(id);
    }

    public Order createOrder(OrderDTO dto) {
        Order order = new Order();
        order.setOneWayDoor(dto.isOneWayDoor());
        order.setTwoWayDoor(dto.isTwoWayDoor());
        order.setOneWayWidth(dto.getOneWayWidth());
        order.setOneWayHeight(dto.getOneWayHeight());
        order.setTwoWayWidth(dto.getTwoWayWidth());
        order.setTwoWayHeight(dto.getTwoWayHeight());
        order.setDescription(dto.getDescription());
        order.setPhoneNumber(dto.getPhoneNumber());
        order.setDone(false);
        return orderRepository.save(order);
    }

    public Optional<Order> updateDoneStatus(Long id, boolean done) {
        return orderRepository.findById(id).map(order -> {
            order.setDone(done);
            return orderRepository.save(order);
        });
    }

    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }
}