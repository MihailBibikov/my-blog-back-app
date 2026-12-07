/*
package ru.bibikov.myblogbackapp.utils;

import ru.bibikov.myblogbackapp.dto.*;
import ru.bibikov.myblogbackapp.model.Comment;
import ru.bibikov.myblogbackapp.model.Post;
import ru.bibikov.myblogbackapp.model.Tag;

import java.util.List;
import java.util.Set;

public class DataUtil {
    public static Post getPostTransient(){
        return Post.builder()
                .title("Java")
                .text("I love java")
                .likesCount(4)
                .commentsCount(12)
                .image("a2527c38-6aae-49ab-be9d-93ef621b582f.png")
                .tags(Set.of(getTagJavaPersisted(),getTagEqualPersisted()))
                .build();
    }
    public static Post getPostPersisted(){
        return Post.builder()
                .id(444L)
                .title("Java")
                .text("I love java")
                .likesCount(4)
                .commentsCount(12)
                .image("a2527c38-6aae-49ab-be9d-93ef621b582f.png")
                .tags(Set.of(getTagJavaPersisted(),getTagEqualPersisted()))
                .build();
    }
    public static Post getPostPersistedWithoutTags(){
        return Post.builder()
                .id(444L)
                .title("Java")
                .text("I love java")
                .likesCount(4)
                .commentsCount(12)
                .image("a2527c38-6aae-49ab-be9d-93ef621b582f.png")
                .tags(Set.of())
                .build();
    }
    public static Comment getCommentTransient(){
        return Comment.builder()
                .text("Java is cool")
                .post(getPostPersisted())
                .build();
    }
    public static Comment getCommentPersisted(){
        return Comment.builder()
                .id(1L)
                .text("Java is cool")
                .post(getPostPersisted())
                .build();
    }
    public static Tag getTagJavaTransient(){
        return Tag.builder()
                .name("Java")
                .build();
    }
    public static Tag getTagJavaPersisted(){
        return Tag.builder()
                .id(123L)
                .name("Java")
                .build();
    }
    public static Tag getTagEqualTransient(){
        return Tag.builder()
                .name("Equal")
                .build();
    }
    public static Tag getTagEqualPersisted(){
        return Tag.builder()
                .id(222L)
                .name("Equal")
                .build();
    }
    public static CreatePostRequest getPostRequest(){
        return CreatePostRequest.builder()
                .title("Java")
                .text("I love Java!")
                .tags(List.of("java","love_java"))
                .build();
    }
    public static Post getPostDto(){
        return Post.builder()
                .id(111L)
                .title("Java")
                .text("I love Java!")
                .tags(Set.of(getTagJavaPersisted(),getTagEqualPersisted()))
                .likesCount(0)
                .commentsCount(0)
                .build();
    }
    public static PostPreviewDto getPostPreviewDto(){
        return PostPreviewDto.builder()
                .id(100L)
                .title("New post")
                .text("Text posts")
                .tags(List.of("spring","test"))
                .likesCount(0)
                .commentsCount(0)
                .build();
    }
    public static UpdatePostRequest getUpdatePost(){
        return UpdatePostRequest.builder()
                .id(100L)
                .title("New post")
                .text("Text posts")
                .tags(List.of("spring","test"))
                .build();
    }
    public static CreateCommentRequest getCreateCommentRequest(){
        return CreateCommentRequest.builder()
                .postId(111L)
                .text("Yeah, its cool!")
                .build();
    }

    public static Comment getComment() {
        return Comment.builder()
                .id(999L)
                .post(getPostPersisted())
                .text("Yeah, its cool!")
                .build();
    }

    public static CommentResponse getCommentResponse() {
        return CommentResponse.builder()
                .id(999L)
                .postId(111L)
                .text("Yeah, its cool!")
                .build();
    }
}
*/
