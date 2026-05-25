package org.example.ss10_05.dto;

import lombok.Data;

@Data
public class CheckoutRequest {

    private String orderCode;

    private Double amount;
}
