package com.example.purchasys.dto.admin.user;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "User list response")

public class UserListResponse {
    
    @Schema(description = "User list")
    private List<UserResponse> users;

    @Schema(description = "Current page", example = "1")
    private int currentPage;

    @Schema(description = "Total pages", example = "10")
    private int totalPages;

    @Schema(description = "Total number of users", example = "100")
    private long totalUsers;

    @Schema(description = "Number of items per page", example = "10")
    private int pageSize;
}
