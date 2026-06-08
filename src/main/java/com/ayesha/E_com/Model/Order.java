package com.ayesha.E_com.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Order {

    @Id
    private int orderId;
    private int productId;
    private int quantity;
    private double price;
    private String productName;
}
