/*
package ru.bibikov.myblogbackapp.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import ru.bibikov.myblogbackapp.dto.CommentResponse;
import ru.bibikov.myblogbackapp.dto.CreateCommentRequest;
import ru.bibikov.myblogbackapp.exception.comment.CommentWithIdNotFound;
import ru.bibikov.myblogbackapp.exception.global.GlobalExceptionHandler;
import ru.bibikov.myblogbackapp.exception.post.PostWithIdNotFound;
import ru.bibikov.myblogbackapp.model.Comment;
import ru.bibikov.myblogbackapp.service.CommentService;
import ru.bibikov.myblogbackapp.utils.DataUtil;

import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class CommentRestControllerTest {

    @Mock
    private CommentService service;

    @InjectMocks
    private CommentRestController controller;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(controller)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    @Test
    void createCommentSuccess() throws Exception {
        CreateCommentRequest request = DataUtil.getCreateCommentRequest();
        String json = """
                {
                    "postId": 111,
                    "text": "Yeah, its cool!"
                }
                """;
        Comment example = DataUtil.getComment();

        when(service.createComment(request.getPostId(), request.getText())).thenReturn(example);

        mockMvc.perform(post("/api/posts/{id}/comments", request.getPostId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(example.getId()))
                .andExpect(jsonPath("$.postId").value(example.getPost().getId()))
                .andExpect(jsonPath("$.text").value(example.getText()));

        verify(service).createComment(request.getPostId(), request.getText());
    }

    @Test
    void createCommentPostIdNotFound() throws Exception {
        String json = """
                {
                    "postId": 111,
                    "text": "Yeah, its cool!"
                }
                """;

        when(service.createComment(anyLong(), anyString())).thenThrow(new PostWithIdNotFound("Пост с таким ID не найден "));

        mockMvc.perform(post("/api/posts/{id}/comments", 111L)
                        .contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isNotFound())
                .andExpect(content().string("Пост с таким ID не найден "));

        verify(service).createComment(anyLong(), anyString());
    }

    @Test
    void getComments() throws Exception {
        Long postId = 111L;
        List<Comment> comments =List.of(DataUtil.getComment(),DataUtil.getCommentPersisted());
        when(service.getComments(anyLong())).thenReturn(comments);

        mockMvc.perform(get("/api/posts/{id}/comments",postId)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$",hasSize(2)))
                .andExpect(jsonPath("$[0].text").value(comments.get(0).getText()))
                .andExpect(jsonPath("$[1].text").value(comments.get(1).getText()));

        verify(service).getComments(postId);
    }

    @Test
    void getCommentsPostIdNofFound() throws Exception{
        when(service.getComments(111L)).thenThrow(new PostWithIdNotFound("Пост с таким ID не найден "));

        mockMvc.perform(get("/api/posts/{id}/comments", 111L)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(content().string("Пост с таким ID не найден "));

        verify(service).getComments(111L);
    }

    @Test
    void getComment() throws Exception {
        Comment comment = DataUtil.getComment();
        when(service.getComment(comment.getId(), comment.getPost().getId())).thenReturn(comment);

        mockMvc.perform(get("/api/posts/{id}/comments/{commentId}", comment.getPost().getId(), comment.getId())
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(comment.getId()))
                .andExpect(jsonPath("$.postId").value(comment.getPost().getId()))
                .andExpect(jsonPath("$.text").value(comment.getText()));

        verify(service).getComment(comment.getId(), comment.getPost().getId());
    }

    @Test
    void getCommentPostIdNotFound() throws Exception {
        when(service.getComment(anyLong(), anyLong())).thenThrow(new PostWithIdNotFound("Пост с таким ID не найден "));

        mockMvc.perform(get("/api/posts/{id}/comments/{commentId}", 111L, 999L)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(content().string("Пост с таким ID не найден "));

        verify(service).getComment(anyLong(), anyLong());
    }

    @Test
    void getCommentIdNotFound() throws Exception {
        when(service.getComment(anyLong(), anyLong())).thenThrow(new CommentWithIdNotFound("Комментарий с таким ID не найден "));

        mockMvc.perform(get("/api/posts/{id}/comments/{commentId}", 111L, 999L)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(content().string("Комментарий с таким ID не найден "));

        verify(service).getComment(anyLong(), anyLong());
    }

    @Test
    void updateComment() throws Exception {
        Comment comment = DataUtil.getComment();
        CommentResponse request = DataUtil.getCommentResponse();
        String json = """
                {
                    "id": 999,
                    "postId": 111,
                    "text": "Yeah, its cool!"
                }
                """;

        when(service.updateComment(request.getId(), request.getPostId(), request.getText())).thenReturn(comment);

        mockMvc.perform(put("/api/posts/{id}/comments/{commentId}", request.getPostId(), request.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(comment.getId()))
                .andExpect(jsonPath("$.postId").value(comment.getPost().getId()))
                .andExpect(jsonPath("$.text").value(comment.getText()));

        verify(service).updateComment(request.getId(), request.getPostId(), request.getText());
    }

    @Test
    void updateCommentPostIdNotFound() throws Exception {
        String json = """
                {
                    "id": 999,
                    "postId": 111,
                    "text": "Yeah, its cool!"
                }
                """;
        when(service.updateComment(anyLong(), anyLong(), anyString())).thenThrow(new PostWithIdNotFound("Пост с таким ID не найден "));

        mockMvc.perform(put("/api/posts/{id}/comments/{commentId}", 111L, 999L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isNotFound())
                .andExpect(content().string("Пост с таким ID не найден "));

        verify(service).updateComment(anyLong(), anyLong(), anyString());
    }

    @Test
    void updateCommentIdNotFound() throws Exception {
        String json = """
                {
                    "id": 999,
                    "postId": 111,
                    "text": "Yeah, its cool!"
                }
                """;
        when(service.updateComment(anyLong(), anyLong(), anyString())).thenThrow(new CommentWithIdNotFound("Комментарий с таким ID не найден "));

        mockMvc.perform(put("/api/posts/{id}/comments/{commentId}", 111L, 999L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isNotFound())
                .andExpect(content().string("Комментарий с таким ID не найден "));

        verify(service).updateComment(anyLong(), anyLong(), anyString());
    }

    @Test
    void deleteComment() throws Exception {
        Long id = 999L;
        Long postId = 111L;
        doNothing().when(service).deleteComment(id, postId);

        mockMvc.perform(delete("/api/posts/{id}/comments/{commentId}", postId, id)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());

        verify(service).deleteComment(id, postId);
    }

    @Test
    void deleteCommentPostIdNotFound() throws Exception {
        doThrow(new PostWithIdNotFound("Пост с таким ID не найден ")).when(service).deleteComment(anyLong(), anyLong());

        mockMvc.perform(delete("/api/posts/{id}/comments/{commentId}", 111L, 999L)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(content().string("Пост с таким ID не найден "));

        verify(service).deleteComment(anyLong(), anyLong());
    }

    @Test
    void deleteCommentIdNotFound() throws Exception {
        doThrow(new CommentWithIdNotFound("Комментарий с таким ID не найден ")).when(service).deleteComment(anyLong(), anyLong());

        mockMvc.perform(delete("/api/posts/{id}/comments/{commentId}", 111L, 999L)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(content().string("Комментарий с таким ID не найден "));

        verify(service).deleteComment(anyLong(), anyLong());
    }

}
*/
