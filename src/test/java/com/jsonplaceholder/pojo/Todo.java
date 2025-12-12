package com.jsonplaceholder.pojo;

import lombok.*;

/**
 * POJO for Todo object
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode
public class Todo {
    private Integer userId;
    private Integer id;
    private String title;
    private Boolean completed;
}
