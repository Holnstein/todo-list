package ru.elf.todolist.repository;

import org.jspecify.annotations.NullMarked;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Repository;
import ru.elf.todolist.model.domain.Task;

import java.util.List;

@Repository
@NullMarked
public interface TaskRepository extends JpaRepository<Task, Long> {
    @NonNull
    Page<Task> findAll(Pageable pageable);

    List<Task> findByTitleContainingIgnoreCase(String title);

    Page<Task> findByCompleted(boolean completed, Pageable pageable);
}
