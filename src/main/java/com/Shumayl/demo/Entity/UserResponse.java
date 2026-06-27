package com.Shumayl.demo.Entity;


import lombok.*;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponse implements Serializable {
    private Integer userid;
    private String username;
    private Integer age;

}
