package ru.bibikov.myblogbackapp.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateCommentRequest {

    @Schema(
            description = "Текст комментария",
            example = "Отличная статья!",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String text;
    @Schema(description = "ID поста", example = "1")
    private Long postId;

}