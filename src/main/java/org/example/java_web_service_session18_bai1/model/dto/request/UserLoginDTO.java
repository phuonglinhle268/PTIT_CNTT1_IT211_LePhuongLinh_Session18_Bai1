package org.example.java_web_service_session18_bai1.model.dto.request;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class UserLoginDTO {
    private String username;
    private String password;
}
