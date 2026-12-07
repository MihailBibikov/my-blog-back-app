package ru.bibikov.myblogbackapp.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ru.bibikov.myblogbackapp.model.Tag;


import java.util.List;
import java.util.Set;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdatePostRequest {

    private Long id;
    @NotBlank
    @Schema(description = "Новый заголовок поста", example = "Изучаем Spring Boot")
    private String title;

    @NotBlank
    @Schema(description = "Новый текст поста", example = "Продолжаем изучать Spring Framework")
    private String text;

    @Schema(description = "Новый список тегов", example = "[\"Java\", \"Spring Boot\"]")
    private List<String> tags;

}