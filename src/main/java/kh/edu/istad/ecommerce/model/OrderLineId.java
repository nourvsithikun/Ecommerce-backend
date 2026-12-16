package kh.edu.istad.ecommerce.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.Objects;

@Getter
@Setter
@NoArgsConstructor
public class OrderLineId implements Serializable {
    private Integer id;
    private Order order;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        OrderLineId that = (OrderLineId) o;
        return Objects.equals(id, that.id) && Objects.equals(order.getId(), that.order.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, order.getId());
    }
}