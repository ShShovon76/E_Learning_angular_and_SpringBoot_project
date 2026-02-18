package com.example.E_learning_projectBackend.repository;

import com.example.E_learning_projectBackend.entity.eLessons;
import com.example.E_learning_projectBackend.enums.LessonType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LessonRepository extends JpaRepository<eLessons, Long> {

    List<eLessons> findByCourseId(Long courseId);

    List<eLessons> findByCourseIdOrderByOrderAsc(Long courseId);

    List<eLessons> findByCourseIdAndType(Long courseId, LessonType type);

    Optional<eLessons> findByCourseIdAndOrder(Long courseId, Integer order);

    @Query("SELECT l FROM Lesson l WHERE l.course.id = :courseId AND l.isFree = true")
    List<eLessons> findFreeLessonsByCourseId(@Param("courseId") Long courseId);

    @Query("SELECT COUNT(l) FROM Lesson l WHERE l.course.id = :courseId")
    Long countByCourseId(@Param("courseId") Long courseId);

    @Query("SELECT SUM(l.duration) FROM Lesson l WHERE l.course.id = :courseId")
    Integer getTotalDurationByCourseId(@Param("courseId") Long courseId);

    @Modifying
    @Query("UPDATE Lesson l SET l.order = l.order + 1 WHERE l.course.id = :courseId AND l.order >= :order")
    void incrementOrderAfter(@Param("courseId") Long courseId, @Param("order") Integer order);

    @Modifying
    @Query("DELETE FROM Lesson l WHERE l.course.id = :courseId")
    void deleteByCourseId(@Param("courseId") Long courseId);

    @Query("SELECT MAX(l.order) FROM Lesson l WHERE l.course.id = :courseId")
    Integer findMaxOrderByCourseId(@Param("courseId") Long courseId);
}
