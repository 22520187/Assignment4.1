package com.example.purchasys.dto.admin.user;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "User stats response")
public class UserStatsRespond {
    @Schema(description = "Total users", example = "100")
    private Long totalUsers;

    @Schema(description = "Active users", example = "80")
    private Long activeUsers;

    @Schema(description = "Disabled users", example = "20")
    private Long disabledUsers;
}
