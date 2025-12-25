package com.karthik.auth.payload;

import com.karthik.auth.entity.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SigninResponse {
    private String accessToken;
    private String tokenType;
    private User user;
}
