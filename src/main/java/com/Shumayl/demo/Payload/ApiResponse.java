package com.Shumayl.demo.Payload;

import lombok.*;
import org.springframework.http.HttpStatus;

@NoArgsConstructor
@Getter
@Setter
@AllArgsConstructor
@Builder
public class ApiResponse {
    public String message;
    public boolean success;
    public HttpStatus status;
}
