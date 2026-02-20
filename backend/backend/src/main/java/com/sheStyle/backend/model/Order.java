package com.sheStyle.backend.model;

import com.sheStyle.backend.model.CartItem;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection="orders")
public class Order {

    @Id
    private String id;
    private String userEmail;
    private List<CartItem> items;
    private double totalPrice;
}
