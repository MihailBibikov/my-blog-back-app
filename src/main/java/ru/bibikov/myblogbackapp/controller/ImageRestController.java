package ru.bibikov.myblogbackapp.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import ru.bibikov.myblogbackapp.service.FileService;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/*
@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
@Slf4j
public class ImageRestController {
    private final FileService service;

    @PutMapping("/{id}/image")
    public ResponseEntity<Void> addOrUpdateImage(@PathVariable(name = "id") Long id,
                                                 @RequestParam(name = "image") MultipartFile file){
        log.info("Загрузка изображения для поста с post_id={}: image={}",id,file);
        String imagePath= service.saveImage(file);
        service.updatePostService(id,imagePath);
        log.info("Добавление в базу данных прошло успешно");
        return ResponseEntity.ok().build();
    }
    @GetMapping("/{id}/image")
    public ResponseEntity<Resource> getImage(@PathVariable(name = "id")Long postId) throws IOException {
        log.debug("Получение изображения для поста с post_id={}",postId);
        String fileName=service.getImage(postId);
        log.debug("Изображение получено");
        Path filePath= Paths.get(service.getUploadDir(),fileName);
        Resource resource=new UrlResource(filePath.toUri());
        String contentType = Files.probeContentType(filePath);
        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(contentType))
                .body(resource);
    }

}
*/
@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Изображения постов", description = "API для загрузки, обновления и получения изображений постов")
public class ImageRestController {

    private final FileService service;

    @PutMapping(
            value = "/{id}/image",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    @Operation(
            summary = "Загрузить или обновить изображение поста",
            description = "Загружает изображение и связывает его с указанным постом"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Изображение успешно загружено или обновлено"),
            @ApiResponse(responseCode = "400", description = "Некорректный файл или отсутствует изображение"),
            @ApiResponse(responseCode = "404", description = "Пост не найден"),
            @ApiResponse(responseCode = "500", description = "Ошибка при сохранении изображения")
    })
    public ResponseEntity<Void> addOrUpdateImage(

            @Parameter(description = "ID поста", example = "1")
            @PathVariable(name = "id") Long id,

            @Parameter(
                    description = "Файл изображения",
                    required = true,
                    content = @Content(
                            mediaType = MediaType.APPLICATION_OCTET_STREAM_VALUE
                    )
            )
            @RequestParam(name = "image") MultipartFile file) {

        log.info("Загрузка изображения для поста с post_id={}: image={}", id, file);

        String imagePath = service.saveImage(file);
        service.updatePostService(id, imagePath);

        log.info("Добавление в базу данных прошло успешно");

        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}/image")
    @Operation(
            summary = "Получить изображение поста",
            description = "Возвращает изображение указанного поста"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Изображение успешно получено",
                    content = @Content(
                            mediaType = "image/jpeg",
                            schema = @Schema(type = "string", format = "binary")
                    )
            ),
            @ApiResponse(responseCode = "404", description = "Пост или изображение не найдены"),
            @ApiResponse(responseCode = "500", description = "Ошибка при чтении изображения")
    })
    public ResponseEntity<Resource> getImage(

            @Parameter(description = "ID поста", example = "1")
            @PathVariable(name = "id") Long postId) throws IOException {

        log.debug("Получение изображения для поста с post_id={}", postId);

        String fileName = service.getImage(postId);

        log.debug("Изображение получено");

        Path filePath = Paths.get(service.getUploadDir(), fileName);
        Resource resource = new UrlResource(filePath.toUri());

        String contentType = Files.probeContentType(filePath);

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(contentType))
                .body(resource);
    }
}