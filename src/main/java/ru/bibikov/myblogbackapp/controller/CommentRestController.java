
package ru.bibikov.myblogbackapp.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.bibikov.myblogbackapp.dto.CommentResponse;
import ru.bibikov.myblogbackapp.dto.CreateCommentRequest;
import ru.bibikov.myblogbackapp.model.Comment;
import ru.bibikov.myblogbackapp.service.CommentService;

import java.util.List;

/*@Slf4j
@RestController
@RequestMapping("/api/posts")
@AllArgsConstructor
public class CommentRestController {

    private final CommentService commentService;


    @PostMapping("/{id}/comments")
    public CommentResponse createComment(@RequestBody CreateCommentRequest request,
                                         @PathVariable(name = "id")Long postId){
        log.info("Создание нового комментария для поста с id={}: text='{}'",postId,request.getText());
        Comment newComment=commentService.createComment(postId, request.getText());
        log.info("Комментарий успешно создан с id={}",newComment.getId());
        return CommentResponse.builder()
                .id(newComment.getId())
                .text(newComment.getText())
                .postId(newComment.getPost().getId())
                .build();
    }
   @GetMapping("/{id}/comments")
    public List<CommentResponse> getComments(@PathVariable(name = "id")Long postId){
        log.debug("Получение всех комментарий для поста с id={}", postId);
       List<Comment> comments = commentService.getComments(postId);
       log.debug("Получено {} комментариев для поста с id={}", comments.size(), postId);
       return comments.stream()
               .map(comment -> CommentResponse.builder()
                       .id(comment.getId())
                       .text(comment.getText())
                       .postId(comment.getPost().getId())
                       .build())
               .toList();
   }

    @GetMapping("/{id}/comments/{commentId}")
    public CommentResponse getComment(@PathVariable(name = "commentId") Long commentId,
                                      @PathVariable(name = "id") Long postId) {
        log.debug("Получение комментария с comment_id={} и post_id={}", commentId, postId);
        Comment comment = commentService.getComment(commentId, postId);
        return CommentResponse.builder()
                .id(comment.getId())
                .text(comment.getText())
                .postId(comment.getPost().getId())
                .build();
    }

    @PutMapping("/{id}/comments/{commentId}")
    public CommentResponse updateComment(@RequestBody CommentResponse request,
                                         @PathVariable(name = "commentId") Long commentId,
                                         @PathVariable(name = "id") Long postId) {

        log.info("Обновление комментария с comment_id={} и post_id={}: text='{}'", commentId, postId, request.getText());
        Comment comment = commentService.updateComment(commentId, postId, request.getText());
        return CommentResponse.builder()
                .id(comment.getId())
                .text(comment.getText())
                .postId(comment.getPost().getId())
                .build();
    }

    @DeleteMapping("/{id}/comments/{commentId}")
    public ResponseEntity<Void> deleteComment(@PathVariable(name = "commentId") Long commentId,
                                              @PathVariable(name = "id") Long postId) {
        log.info("Удаление комментария по comment_id={} и post_id={}", commentId, postId);
        commentService.deleteComment(commentId, postId);
        log.info("Комментраий с id={} успешно удален", commentId);
        return ResponseEntity.ok().build();
    }

}
*/

@Slf4j
@RestController
@RequestMapping("/api/posts")
@AllArgsConstructor
@Tag(name = "Комментарии", description = "API для управления комментариями к публикациям")
public class CommentRestController {

    private final CommentService commentService;

    @PostMapping("/{id}/comments")
    @Operation(
            summary = "Создать комментарий",
            description = "Создаёт новый комментарий для указанного поста"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Комментарий успешно создан"),
            @ApiResponse(responseCode = "400", description = "Некорректные данные запроса"),
            @ApiResponse(responseCode = "404", description = "Пост не найден")
    })
    public CommentResponse createComment(
            @RequestBody
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Данные нового комментария",
                    required = true
            )
            CreateCommentRequest request,

            @Parameter(description = "ID поста", example = "1")
            @PathVariable(name = "id") Long postId) {

        log.info("Создание нового комментария для поста с id={}: text='{}'",
                postId, request.getText());

        Comment newComment = commentService.createComment(postId, request.getText());

        log.info("Комментарий успешно создан с id={}", newComment.getId());

        return CommentResponse.builder()
                .id(newComment.getId())
                .text(newComment.getText())
                .postId(newComment.getPost().getId())
                .build();
    }

    @GetMapping("/{id}/comments")
    @Operation(
            summary = "Получить все комментарии",
            description = "Возвращает список всех комментариев указанного поста"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список комментариев успешно получен"),
            @ApiResponse(responseCode = "404", description = "Пост не найден")
    })
    public List<CommentResponse> getComments(
            @Parameter(description = "ID поста", example = "1")
            @PathVariable(name = "id") Long postId) {

        log.debug("Получение всех комментарий для поста с id={}", postId);

        List<Comment> comments = commentService.getComments(postId);

        log.debug("Получено {} комментариев для поста с id={}",
                comments.size(), postId);

        return comments.stream()
                .map(comment -> CommentResponse.builder()
                        .id(comment.getId())
                        .text(comment.getText())
                        .postId(comment.getPost().getId())
                        .build())
                .toList();
    }

    @GetMapping("/{id}/comments/{commentId}")
    @Operation(
            summary = "Получить комментарий",
            description = "Возвращает конкретный комментарий указанного поста"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Комментарий найден"),
            @ApiResponse(responseCode = "404", description = "Пост или комментарий не найден")
    })
    public CommentResponse getComment(
            @Parameter(description = "ID комментария", example = "10")
            @PathVariable(name = "commentId") Long commentId,

            @Parameter(description = "ID поста", example = "1")
            @PathVariable(name = "id") Long postId) {

        log.debug("Получение комментария с comment_id={} и post_id={}",
                commentId, postId);

        Comment comment = commentService.getComment(commentId, postId);

        return CommentResponse.builder()
                .id(comment.getId())
                .text(comment.getText())
                .postId(comment.getPost().getId())
                .build();
    }
    @PutMapping("/{id}/comments/{commentId}")
    @Operation(
            summary = "Обновить комментарий",
            description = "Изменяет текст существующего комментария"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Комментарий успешно обновлён"),
            @ApiResponse(responseCode = "400", description = "Некорректные данные запроса"),
            @ApiResponse(responseCode = "404", description = "Пост или комментарий не найден")
    })
    public CommentResponse updateComment(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Новые данные комментария",
                    required = true
            )
            @RequestBody CommentResponse request,

            @Parameter(description = "ID комментария", example = "10")
            @PathVariable(name = "commentId") Long commentId,

            @Parameter(description = "ID поста", example = "1")
            @PathVariable(name = "id") Long postId) {

        log.info("Обновление комментария с comment_id={} и post_id={}: text='{}'",
                commentId, postId, request.getText());

        Comment comment = commentService.updateComment(
                commentId, postId, request.getText());

        return CommentResponse.builder()
                .id(comment.getId())
                .text(comment.getText())
                .postId(comment.getPost().getId())
                .build();
    }

    @DeleteMapping("/{id}/comments/{commentId}")
    @Operation(
            summary = "Удалить комментарий",
            description = "Удаляет комментарий указанного поста"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Комментарий успешно удалён"),
            @ApiResponse(responseCode = "404", description = "Пост или комментарий не найден")
    })
    public ResponseEntity<Void> deleteComment(
            @Parameter(description = "ID комментария", example = "10")
            @PathVariable(name = "commentId") Long commentId,

            @Parameter(description = "ID поста", example = "1")
            @PathVariable(name = "id") Long postId) {

        log.info("Удаление комментария по comment_id={} и post_id={}",
                commentId, postId);

        commentService.deleteComment(commentId, postId);

        log.info("Комментарий с id={} успешно удалён", commentId);

        return ResponseEntity.ok().build();
    }
}