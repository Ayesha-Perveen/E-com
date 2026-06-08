package com.ayesha.E_com.Model;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class User {

    private int userId;
    private String userFName;
    private String userLName;
    private String userEmail;
    private String userPassword;
    private LocalDateTime userCreatedAt;
    private LocalDateTime userUpdatedAt;
    
}
