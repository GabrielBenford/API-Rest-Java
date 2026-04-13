package com.Gabriel.Backend.model;

import lombok.*;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class ProductsModel {
    private Long id;
    private String name;
    private int age;
    private String degree;

}


