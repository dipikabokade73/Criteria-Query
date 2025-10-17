package com.example.criteria.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "ITEM")
public class Item {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String itemName;
    private String itemDescription;
    private Integer itemPrice;
}
