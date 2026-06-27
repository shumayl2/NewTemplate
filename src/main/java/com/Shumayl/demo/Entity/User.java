package com.Shumayl.demo.Entity;


import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String name;

    private Integer age;

    private String status;
    private LocalDateTime createdDate;


    @PrePersist
    public void prePersist(){
        this.status = "PENDING";
        this.createdDate = LocalDateTime.now();
    }





}
