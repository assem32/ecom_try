package com.ecom.ecom.payload;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDto {
    private Long id;
    private String productName;
    private String productDescription;
    private String productImage;
    private Integer productQuantity;
    private Double productPrice;
    private Double discount;
    private Double specialPrice;
}
