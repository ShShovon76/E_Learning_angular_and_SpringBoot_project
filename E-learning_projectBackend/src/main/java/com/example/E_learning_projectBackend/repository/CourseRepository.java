package com.example.E_learning_projectBackend.repository;

import com.example.E_learning_projectBackend.entity.Course;
import com.example.E_learning_projectBackend.enums.Level;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    List<Course> findByInstructorId(Long instructorId);

    List<Course> findByCategory(String category);

    List<Course> findByLevel(Level level);

    List<Course> findByIsFeaturedTrue();

    List<Course> findByTitleContainingIgnoreCase(String title);

    List<Course> findByDescriptionContainingIgnoreCase(String description);

    @Query("SELECT c FROM Course c WHERE c.title LIKE %:keyword% OR c.description LIKE %:keyword%")
    List<Course> findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(
            @Param("keyword") String keyword);

    @Query("SELECT c FROM Course c WHERE c.price <= :maxPrice")
    List<Course> findByPriceLessThanEqual(@Param("maxPrice") Double maxPrice);

    @Query("SELECT c FROM Course c WHERE c.rating >= :minRating")
    List<Course> findByRatingGreaterThanEqual(@Param("minRating") Double minRating);

    @Query("SELECT c FROM Course c ORDER BY c.students DESC")
    List<Course> findAllOrderByStudentsDesc();

    @Query("SELECT c FROM Course c ORDER BY c.rating DESC")
    List<Course> findAllOrderByRatingDesc();

    @Query("SELECT c FROM Course c ORDER BY c.createdDate DESC")
    List<Course> findAllOrderByCreatedDateDesc();

    @Query("SELECT COUNT(c) FROM Course c WHERE c.instructor.id = :instructorId")
    Long countByInstructorId(@Param("instructorId") Long instructorId);

    @Query("SELECT AVG(c.rating) FROM Course c WHERE c.instructor.id = :instructorId")
    Double findAverageRatingByInstructorId(@Param("instructorId") Long instructorId);

    boolean existsByTitleAndInstructorId(String title, Long instructorId);
}
