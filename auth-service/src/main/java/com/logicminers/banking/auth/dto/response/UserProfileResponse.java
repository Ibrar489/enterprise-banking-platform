package com.logicminers.banking.auth.dto.response;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class UserProfileResponse {

    private UUID userId;

    private String email;

    private String role;
}