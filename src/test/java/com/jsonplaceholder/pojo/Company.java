package com.jsonplaceholder.pojo;

import lombok.*;

/**
 * POJO for Company information within User
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode
public class Company {
    private String name;
    private String catchPhrase;
    private String bs;
}
