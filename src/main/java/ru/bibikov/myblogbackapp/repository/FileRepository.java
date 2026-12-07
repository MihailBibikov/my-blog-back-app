package ru.bibikov.myblogbackapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.bibikov.myblogbackapp.model.Post;

public interface FileRepository extends JpaRepository<Post,Long> {
}
