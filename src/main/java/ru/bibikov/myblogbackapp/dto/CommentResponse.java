package ru.bibikov.myblogbackapp.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CommentResponse {

    @Schema(description = "Уникальный ID комментария", example = "10")
    private Long id;
    @Schema(description = "Текст комментария", example = "Отличная статья!")
    private String text;
    @Schema(description = "ID поста", example = "1")
    private Long postId;
}
