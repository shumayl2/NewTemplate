package com.Shumayl.demo.Dto;


import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CronUpdateRequest {

    private String taskName;
    private String cronExpression;
}
