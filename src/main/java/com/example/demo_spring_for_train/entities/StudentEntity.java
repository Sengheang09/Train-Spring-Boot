package com.example.demo_spring_for_train.entities;


import lombok.*;

//@Setter
//@Getter
@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentEntity {

    private Long id;

    private String name;

    private String gender;

    private String email;


}
