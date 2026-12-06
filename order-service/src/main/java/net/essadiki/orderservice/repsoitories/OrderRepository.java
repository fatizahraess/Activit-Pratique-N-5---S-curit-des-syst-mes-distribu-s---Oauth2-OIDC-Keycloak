package net.essadiki.orderservice.repsoitories;


import net.essadiki.orderservice.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, String> {
}
