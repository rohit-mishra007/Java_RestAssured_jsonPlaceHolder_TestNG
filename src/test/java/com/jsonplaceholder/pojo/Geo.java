package com.jsonplaceholder.pojo;

import lombok.*;

/**
 * POJO for Geo information within Address
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode
public class Geo {
    private String lat;
    private String lng;
}
