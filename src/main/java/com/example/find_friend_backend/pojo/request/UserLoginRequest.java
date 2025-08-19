package com.example.find_friend_backend.pojo.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserLoginRequest implements Serializable {
    @Serial
    private static final long serialVersionUID = -2413437105876952377L;
    private String userAccount;
    private String userPassword;
}
