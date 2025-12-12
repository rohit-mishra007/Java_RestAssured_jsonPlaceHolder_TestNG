package com.jsonplaceholder.pojo;

import lombok.*;

/**
 * POJO for Address information within User
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode
public class Address {
    private String street;
    private String suite;
    private String city;
    private String zipcode;
    private Geo geo;
}
