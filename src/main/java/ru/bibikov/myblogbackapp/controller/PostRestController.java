package ru.bibikov.myblogbackapp.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import lombok.ToString;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.bibikov.myblogbackapp.dto.*;
import ru.bibikov.myblogbackapp.model.Post;
import ru.bibikov.myblogbackapp.service.PostService;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.net.URI;
import java.util.List;
import java.util.Set;


/*@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
@Slf4j
@ToString
public class PostRestController {

    private final PostService postService;



    @PostMapping()
    public ResponseEntity<PostPreviewDto> createPost(@RequestBody CreatePostRequest request){
        log.info("Создание поста: title='{}',text='{}',tags={}",request.getTitle(),request.getText(),request.getTags());
        PostPreviewDto post=postService.createPost(request.getTitle(),request.getText(),request.getTags());
        log.info("Пост успешно создан с id={}",post.getId());
        URI location=URI.create("/api/posts/"+post.getId());
        return ResponseEntity
                .created(location)
                .body(post);
    }

    @GetMapping()
    public PostResponse getPosts(@RequestParam(name = "search",required = false,defaultValue = "") String search,
                                 @RequestParam(name = "pageNumber") int pageNumber,
                                 @RequestParam(name = "pageSize") int pageSize){
        log.debug("Запрос постов: search='{}', page={}, size={}",search,pageNumber,pageSize);
        PostResponse response= postService.findAll(search,pageNumber,pageSize);
        return response;
    }
    @GetMapping("/{id}")
    public PostPreviewDto getPost(@PathVariable(name = "id") Long id){

        log.debug("Запрос поста по id={}",id);
        Post post=postService.findById(id);
        return PostPreviewDto.builder()
                .id(post.getId())
                .title(post.getTitle())
                .text(post.getText())
                .tags(post.getTags().stream().map(Tag::getName).toList() != null ? post.getTags().stream().map(Tag::getName).toList() : List.of())
                .likesCount(post.getLikesCount())
                .commentsCount(post.getCommentsCount())
                .build();
    }
    @PutMapping("/{id}")
    public PostPreviewDto updatePost(@PathVariable(name = "id") Long id,
                                     @RequestBody UpdatePostRequest request){
        log.info("Обновление поста с id='{}': title='{}', text='{}', tags={}",id,request.getTitle(),request.getText(),request.getTags());
        return postService.updatePost(id,request.getTitle(),request.getText(),request.getTags());
    }
        @DeleteMapping("/{id}")
        public ResponseEntity<Void> deletePost(@PathVariable(name = "id") Long id){
            log.info("Удаление поста с id={}",id);
            postService.deletePost(id);
            return ResponseEntity.ok().build();
        }

        @PostMapping("/{id}/likes")
    public ResponseEntity<Integer> likesIncrement(@PathVariable(name="id") Long id){
        log.info("Инкрементация лайков по id={}",id);
        return ResponseEntity.ok(postService.likesIncrement(id));
    }
}*/
@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
@Slf4j
@ToString
@Tag(
        name = "Посты",
        description = "API для создания, получения, обновления и удаления публикаций"
)
public class PostRestController {

    private final PostService postService;

    @PostMapping
    @Operation(
            summary = "Создать пост",
            description = "Создаёт новую публикацию с заголовком, текстом и тегами"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Пост успешно создан"),
            @ApiResponse(responseCode = "400", description = "Некорректные данные запроса")
    })
    public ResponseEntity<PostPreviewDto> createPost(

            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Данные нового поста",
                    required = true
            )
            @RequestBody CreatePostRequest request) {

        log.info("Создание поста: title='{}',text='{}',tags={}",
                request.getTitle(), request.getText(), request.getTags());

        PostPreviewDto post = postService.createPost(
                request.getTitle(),
                request.getText(),
                request.getTags()
        );

        log.info("Пост успешно создан с id={}", post.getId());

        URI location = URI.create("/api/posts/" + post.getId());

        return ResponseEntity
                .created(location)
                .body(post);
    }

    @GetMapping
    @Operation(
            summary = "Получить список постов",
            description = "Возвращает посты с возможностью поиска и пагинации"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список постов успешно получен"),
            @ApiResponse(responseCode = "400", description = "Некорректные параметры пагинации")
    })
    public PostResponse getPosts(

            @Parameter(
                    description = "Поисковый запрос по постам",
                    example = "Spring Boot",
                    required = false
            )
            @RequestParam(name = "search", required = false, defaultValue = "")
            String search,

            @Parameter(
                    description = "Номер страницы",
                    example = "0",
                    required = true
            )
            @RequestParam(name = "pageNumber")
            int pageNumber,

            @Parameter(
                    description = "Количество постов на странице",
                    example = "10",
                    required = true
            )
            @RequestParam(name = "pageSize")
            int pageSize) {

        log.debug("Запрос постов: search='{}', page={}, size={}",
                search, pageNumber, pageSize);

        return postService.findAll(search, pageNumber, pageSize);
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Получить пост по ID",
            description = "Возвращает подробную информацию о конкретном посте"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Пост успешно найден"),
            @ApiResponse(responseCode = "404", description = "Пост не найден")
    })
    public PostPreviewDto getPost(

            @Parameter(
                    description = "Уникальный идентификатор поста",
                    example = "1"
            )
            @PathVariable(name = "id") Long id) {

        log.debug("Запрос поста по id={}", id);

        Post post = postService.findById(id);

        return PostPreviewDto.builder()
                .id(post.getId())
                .title(post.getTitle())
                .text(post.getText())
                .tags(post.getTags().stream()
                        .map(ru.bibikov.myblogbackapp.model.Tag::getName)
                        .toList())
                .likesCount(post.getLikesCount())
                .commentsCount(post.getCommentsCount())
                .build();
    }
    @PutMapping("/{id}")
    @Operation(
            summary = "Обновить пост",
            description = "Обновляет заголовок, текст и теги существующего поста"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Пост успешно обновлён"),
            @ApiResponse(responseCode = "400", description = "Некорректные данные запроса"),
            @ApiResponse(responseCode = "404", description = "Пост не найден")
    })
    public PostPreviewDto updatePost(

            @Parameter(
                    description = "Уникальный идентификатор поста",
                    example = "1"
            )
            @PathVariable(name = "id") Long id,

            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Новые данные поста",
                    required = true
            )
            @RequestBody UpdatePostRequest request) {

        log.info("Обновление поста с id='{}': title='{}', text='{}', tags={}",
                id, request.getTitle(), request.getText(), request.getTags());

        return postService.updatePost(
                id,
                request.getTitle(),
                request.getText(),
                request.getTags()
        );
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Удалить пост",
            description = "Удаляет пост по его идентификатору"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Пост успешно удалён"),
            @ApiResponse(responseCode = "404", description = "Пост не найден")
    })
    public ResponseEntity<Void> deletePost(

            @Parameter(
                    description = "Уникальный идентификатор поста",
                    example = "1"
            )
            @PathVariable(name = "id") Long id) {

        log.info("Удаление поста с id={}", id);

        postService.deletePost(id);

        return ResponseEntity.ok().build();
    }

    @PostMapping("/{id}/likes")
    @Operation(
            summary = "Поставить лайк",
            description = "Увеличивает количество лайков указанного поста на единицу"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Лайк успешно добавлен"),
            @ApiResponse(responseCode = "404", description = "Пост не найден")
    })
    public ResponseEntity<Integer> likesIncrement(

            @Parameter(
                    description = "Уникальный идентификатор поста",
                    example = "1"
            )
            @PathVariable(name = "id") Long id) {

        log.info("Инкрементация лайков по id={}", id);

        return ResponseEntity.ok(postService.likesIncrement(id));
    }
}
