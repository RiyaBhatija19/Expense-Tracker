package com.sgt.expense.tracker.dto;

import lombok.*;

@Getter
@Setter
//@AllArgsConstructor
//@NoArgsConstructor
//@ToString
//@EqualsAndHashCode
//@Data-gives everything

public class RegisterRequestDTO {
    String username;
    String password;
    String email;
    String phone;
}

