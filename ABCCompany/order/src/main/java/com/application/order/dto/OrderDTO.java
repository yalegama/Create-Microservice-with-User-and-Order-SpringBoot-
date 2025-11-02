package com.application.order.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class OrderDTO {
    private int id;
    private int item;
    private String date;
    private int amount;
}
