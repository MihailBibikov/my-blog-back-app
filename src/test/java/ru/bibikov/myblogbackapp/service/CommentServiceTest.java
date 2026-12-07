/*
package ru.bibikov.myblogbackapp.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.bibikov.myblogbackapp.exception.comment.CommentIdIsNull;
import ru.bibikov.myblogbackapp.exception.comment.CommentWithIdNotFound;
import ru.bibikov.myblogbackapp.exception.post.PostIdIsNull;
import ru.bibikov.myblogbackapp.exception.post.PostWithIdNotFound;
import ru.bibikov.myblogbackapp.model.Comment;
import ru.bibikov.myblogbackapp.model.Post;
import ru.bibikov.myblogbackapp.repository.CommentRepository;
import ru.bibikov.myblogbackapp.repository.PostRepository;
import ru.bibikov.myblogbackapp.utils.DataUtil;


import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CommentServiceTest {

    @Mock
    private CommentRepository repository;

    @Mock
    private PostRepository postRepository;

    @InjectMocks
    private CommentService service;

    @Test
    void createCommentSuccess() {
        Comment comment= DataUtil.getCommentPersisted();
        Post post =DataUtil.getPostPersisted();

        when(postRepository.existsById(anyLong())).thenReturn(true);
        when(postRepository.findById(anyLong())).thenReturn(Optional.of(post));
        when(repository.save(any(Comment.class))).thenReturn(comment);

        Comment result=service.createComment(comment.getPost().getId(),comment.getText());

        assertNotNull(result);
        assertEquals(1L,result.getId());
        assertEquals(comment.getPost(),result.getPost());

        verify(postRepository).existsById(anyLong());
        verify(postRepository).findById(anyLong());
        verify(repository).save(any(Comment.class));
    }

    @Test
    void createCommentPostIdIsNull(){
        PostIdIsNull exception=assertThrows(PostIdIsNull.class,
                ()->service.createComment(null,"Hello"));
        assertEquals("ID поста равен нулю",exception.getMessage());
        verify(postRepository,never()).existsById(anyLong());
        verify(postRepository,never()).findById(anyLong());
        verify(repository,never()).save(any(Comment.class));
    }
    @Test
    void createCommentPostIdNotFound(){
        when(postRepository.existsById(1L)).thenReturn(false);

        PostWithIdNotFound exception=assertThrows(PostWithIdNotFound.class,
                ()->service.createComment(1L,"Hello"));
        assertEquals("Пост с таким ID не найден",exception.getMessage());
        verify(postRepository).existsById(anyLong());
        verify(postRepository,never()).findById(anyLong());
        verify(repository,never()).save(any(Comment.class));
    }

    @Test
    void getComments() {
        Long id=1L;
        Comment comment=Comment.builder()
                .id(3L)
                .post(DataUtil.getPostPersisted())
                .text("Hello everybody")
                .build();
        Comment example=DataUtil.getCommentPersisted();
        when(postRepository.existsById(id)).thenReturn(true);
        when(repository.findAllByPost_Id(id)).thenReturn(List.of(example,comment));

        List<Comment> result=service.getComments(id);

        assertNotNull(result);
        assertEquals(comment,result.get(1));
        assertEquals(example,result.get(0));

        verify(postRepository).existsById(id);
        verify(repository).findAllByPost_Id(id);
    }

    @Test
    void getCommentsPostIdIsNull(){
        PostIdIsNull exception=assertThrows(PostIdIsNull.class,
                ()->service.getComments(null));
        assertEquals("ID поста равен нулю",exception.getMessage());
        verify(repository,never()).findAllByPost_Id(null);
    }

    @Test
    void getCommentsPostIdNotFound(){
        when(postRepository.existsById(1L)).thenReturn(false);

        PostWithIdNotFound exception=assertThrows(PostWithIdNotFound.class,
                ()->service.getComments(1L));
        assertEquals("Пост с таким ID не найден",exception.getMessage());
        verify(postRepository).existsById(1L);
        verify(repository,never()).findAllByPost_Id(1L);
    }

    @Test
    void getComment() {
        Comment example=DataUtil.getCommentPersisted();
        when(repository.existsById(anyLong())).thenReturn(true);
        when(postRepository.existsById(anyLong())).thenReturn(true);
        when(repository.findByIdAndPost_Id(anyLong(),anyLong())).thenReturn(example);

        Comment result=service.getComment(example.getId(),example.getPost().getId());

        assertNotNull(result);
        assertEquals(example.getId(),result.getId());
        assertEquals(example.getPost(),result.getPost());
        assertEquals(example.getText(),result.getText());

        verify(repository).existsById(anyLong());
        verify(postRepository).existsById(anyLong());
        verify(repository).findByIdAndPost_Id(anyLong(),anyLong());
    }

    @Test
    void getCommentCommentIdIsNull(){
        CommentIdIsNull exception=assertThrows(CommentIdIsNull.class,
                ()->service.getComment(null,1L));
        assertEquals("ID комментария равен нулю",exception.getMessage());
        verify(postRepository,never()).existsById(1L);
        verify(repository,never()).findByIdAndPost_Id(null,1L);
    }

    @Test
    void getCommentCommentIdNotFount(){
        when(repository.existsById(1L)).thenReturn(false);

        CommentWithIdNotFound exception=assertThrows(CommentWithIdNotFound.class,
                ()->service.getComment(1L,1L));
        assertEquals("Комментарий с таким ID не найден",exception.getMessage());
        verify(repository).existsById(1L);
        verify(postRepository,never()).existsById(1L);
        verify(repository,never()).findByIdAndPost_Id(1L,1L);
    }

    @Test
    void getCommentPostIdIsNull(){
        when(repository.existsById(1L)).thenReturn(true);
        PostIdIsNull exception=assertThrows(PostIdIsNull.class,
                ()->service.getComment(1L,null));
        assertEquals("ID поста равен нулю",exception.getMessage());
        verify(repository).existsById(1L);
        verify(postRepository,never()).existsById(null);
        verify(repository,never()).findByIdAndPost_Id(1L,null);
    }

    @Test
    void getCommentPostIdNotFound(){
        when(repository.existsById(1L)).thenReturn(true);
        when(postRepository.existsById(1L)).thenReturn(false);

        PostWithIdNotFound exception=assertThrows(PostWithIdNotFound.class,
                ()->service.getComment(1L,1L));
        assertEquals("Пост с таким ID не найден",exception.getMessage());
        verify(repository).existsById(1L);
        verify(postRepository).existsById(1L);
        verify(repository,never()).findByIdAndPost_Id(1L,1L);
    }

   @Test
    void updateComment() {
        Comment example=DataUtil.getCommentPersisted();
        when(repository.existsById(anyLong())).thenReturn(true);
        when(postRepository.existsById(anyLong())).thenReturn(true);
        when(repository.findById(anyLong())).thenReturn(Optional.of(example));
        when(repository.save(any(Comment.class))).thenReturn(example);

        Comment result=service.updateComment(example.getId(),example.getPost().getId(),example.getText());

        assertNotNull(result);
        assertEquals(example.getId(),result.getId());
        assertEquals(example.getPost(),result.getPost());
        assertEquals(example.getText(),result.getText());

        verify(repository).existsById(example.getId());
        verify(postRepository).existsById(example.getPost().getId());
        verify(repository).findById(example.getId());
        verify(repository).save(example);
    }

     @Test
    void updateCommentCommentIdIsNull(){
        CommentIdIsNull exception=assertThrows(CommentIdIsNull.class,
                ()->service.updateComment(null,1L,"Hello"));
        assertEquals("ID комментария равен нулю",exception.getMessage());
        verify(repository,never()).existsById(anyLong());
        verify(postRepository,never()).existsById(1L);
        verify(repository,never()).findById(1L);
        verify(repository,never()).save(any(Comment.class));
    }

    @Test
    void updateCommentCommentIdNotFound(){
        when(repository.existsById(1L)).thenReturn(false);

        CommentWithIdNotFound exception=assertThrows(CommentWithIdNotFound.class,
                ()->service.updateComment(1L,1L,"Hello"));
        assertEquals("Комментарий с таким ID не найден",exception.getMessage());
        verify(repository).existsById(anyLong());
        verify(postRepository,never()).existsById(1L);
        verify(repository,never()).findById(1L);
        verify(repository,never()).save(any(Comment.class));
    }

    @Test
    void updateCommentPostIdIsNull(){
        when(repository.existsById(anyLong())).thenReturn(true);
        PostIdIsNull exception=assertThrows(PostIdIsNull.class,
                ()->service.updateComment(1L,null,"Hello"));
        assertEquals("ID поста равен нулю",exception.getMessage());
        verify(repository).existsById(1L);
        verify(postRepository,never()).existsById(null);
        verify(repository,never()).findById(1L);
        verify(repository,never()).save(any(Comment.class));
    }

    @Test
    void updateCommentPostIdNotFound(){
        when(repository.existsById(anyLong())).thenReturn(true);
        when(postRepository.existsById(anyLong())).thenReturn(false);

        PostWithIdNotFound exception=assertThrows(PostWithIdNotFound.class,
                ()->service.updateComment(1L,1L,null));
        assertEquals("Пост с таким ID не найден",exception.getMessage());
        verify(repository).existsById(1L);
        verify(postRepository).existsById(1L);
        verify(repository,never()).findById(1L);
        verify(repository,never()).save(any(Comment.class));
    }

    @Test
    void deleteComment() {
        Long commentId=1L;
        Post post=DataUtil.getPostPersisted();

        when(repository.existsById(anyLong())).thenReturn(true);
        when(postRepository.existsById(anyLong())).thenReturn(true);
        doNothing().when(repository).deleteById(anyLong());

        service.deleteComment(commentId,post.getId());

        verify(repository).existsById(commentId);
        verify(postRepository).existsById(post.getId());
        verify(repository).deleteById(commentId);
    }

    @Test
    void deleteCommentCommentIdIsNull(){
        CommentIdIsNull exception=assertThrows(CommentIdIsNull.class,
                ()->service.deleteComment(null,1L));
        assertEquals("ID комментария равен нулю",exception.getMessage());
        verify(repository,never()).existsById(null);
        verify(postRepository,never()).existsById(1L);
        verify(repository,never()).deleteById(null);
        verify(postRepository,never()).findById(1L);
    }

    @Test
    void deleteCommentCommentIdNotFound(){
        when(repository.existsById(anyLong())).thenReturn(false);

        CommentWithIdNotFound exception=assertThrows(CommentWithIdNotFound.class,
                ()->service.deleteComment(1L,1L));
        assertEquals("Комментарий с таким ID не найден",exception.getMessage());
        verify(repository).existsById(1L);
        verify(postRepository,never()).existsById(1L);
        verify(repository,never()).deleteById(1L);
        verify(postRepository,never()).findById(1L);
    }

    @Test
    void deleteCommentPostIdIsNull(){
        when(repository.existsById(anyLong())).thenReturn(true);
        PostIdIsNull exception=assertThrows(PostIdIsNull.class,
                ()->service.deleteComment(1L,null));
        assertEquals("ID поста равен нулю",exception.getMessage());
        verify(repository).existsById(1L);
        verify(postRepository,never()).existsById(null);
        verify(repository,never()).deleteById(1L);
        verify(repository,never()).findById(null);
    }

    @Test
    void deleteCommentPostIdNotFound(){
        when(repository.existsById(anyLong())).thenReturn(true);
        when(postRepository.existsById(anyLong())).thenReturn(false);

        PostWithIdNotFound exception=assertThrows(PostWithIdNotFound.class,
                ()->service.deleteComment(1L,1L));
        assertEquals("Пост с таким ID не найден",exception.getMessage());
        verify(repository).existsById(1L);
        verify(postRepository).existsById(1L);
        verify(repository,never()).deleteById(1L);
        verify(postRepository,never()).findById(1L);
    }
}
*/
