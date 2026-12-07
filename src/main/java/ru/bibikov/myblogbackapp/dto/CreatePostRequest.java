package ru.bibikov.myblogbackapp.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CreatePostRequest {

    @NotBlank
    @Schema(description = "Заголовок поста", example = "Знакомство со Spring Boot")
    private String title;

    @NotBlank
    @Schema(description = "Текст публикации", example = "Spring Boot упрощает разработку Java-приложений")
    private String text;

    @Schema(description = "Список тегов", example = "[\"Java\", \"Spring\", \"Backend\"]")
    private List<String> tags;
}
