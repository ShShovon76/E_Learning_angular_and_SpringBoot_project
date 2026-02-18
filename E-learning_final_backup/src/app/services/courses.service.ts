import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Course } from 'src/models/course.model';
import { Observable, map, switchMap, forkJoin, catchError, of, tap } from 'rxjs';
import { Lesson } from 'src/models/lesson.model';
import { Enrollment } from 'src/models/enrollment.model';


@Injectable({
  providedIn: 'root'
})
export class CourseService {
  private apiUrl = 'http://localhost:8080/api'; // Spring Boot default port
  private coursesCache = new Map<number, Course>();

  constructor(private http: HttpClient) {}

  // Get all courses
  getCourses(): Observable<Course[]> {
    return this.http.get<Course[]>(`${this.apiUrl}/courses`).pipe(
      catchError(error => {
        console.error('Error loading courses:', error);
        return of([]);
      })
    );
  }

  // Get single course by ID
  getCourse(id: number): Observable<Course> {
    // Check cache first
    const cachedCourse = this.coursesCache.get(id);
    if (cachedCourse) {
      return of(cachedCourse);
    }

    return this.http.get<Course>(`${this.apiUrl}/courses/${id}`).pipe(
      tap(course => {
        // Cache the course for future requests
        this.coursesCache.set(id, course);
      }),
      catchError(error => {
        console.error(`Error loading course ${id}:`, error);
        throw error;
      })
    );
  }

  // Get featured courses
  getFeaturedCourses(): Observable<Course[]> {
    return this.http.get<Course[]>(`${this.apiUrl}/courses/featured`).pipe(
      catchError(error => {
        console.error('Error loading featured courses:', error);
        return of([]);
      })
    );
  }

  // Get courses by category
  getCoursesByCategory(category: string): Observable<Course[]> {
    return this.http.get<Course[]>(`${this.apiUrl}/courses/category/${category}`).pipe(
      catchError(error => {
        console.error(`Error loading courses by category ${category}:`, error);
        return of([]);
      })
    );
  }

  // Get courses by instructor
  getCoursesByInstructor(instructorId: number): Observable<Course[]> {
    return this.http.get<Course[]>(`${this.apiUrl}/courses/instructor/${instructorId}`).pipe(
      catchError(error => {
        console.error(`Error loading courses for instructor ${instructorId}:`, error);
        return of([]);
      })
    );
  }

  // Search courses
  searchCourses(query: string): Observable<Course[]> {
    const params = new HttpParams().set('keyword', query);
    return this.http.get<Course[]>(`${this.apiUrl}/courses/search`, { params }).pipe(
      catchError(error => {
        console.error(`Error searching courses with query ${query}:`, error);
        return of([]);
      })
    );
  }

  // Create course
  createCourse(courseData: any): Observable<Course> {
  // Extract instructorId from courseData
  const instructorId = courseData.instructorId;
  
  if (!instructorId) {
    throw new Error('instructorId is required in courseData');
  }
  
  // Remove instructorId from the request body to avoid duplication
  const { instructorId: _, ...requestBody } = courseData;
  
  return this.http.post<Course>(
    `${this.apiUrl}/courses/instructor/${instructorId}`, 
    requestBody
  ).pipe(
    tap(createdCourse => {
      // Cache the new course
      this.coursesCache.set(createdCourse.id, createdCourse);
    }),
    catchError(error => {
      console.error('Error creating course:', error);
      throw error;
    })
  );
}


  // Update course
  updateCourse(courseId: number, courseData: any): Observable<Course> {
    return this.http.put<Course>(`${this.apiUrl}/courses/${courseId}`, courseData).pipe(
      tap(updatedCourse => {
        // Update cache
        this.coursesCache.set(courseId, updatedCourse);
      }),
      catchError(error => {
        console.error(`Error updating course ${courseId}:`, error);
        throw error;
      })
    );
  }

  // Update course rating
  updateCourseRating(courseId: number, rating: number): Observable<Course> {
    const params = new HttpParams().set('rating', rating.toString());
    return this.http.put<Course>(`${this.apiUrl}/courses/${courseId}/rating`, null, { params }).pipe(
      tap(updatedCourse => {
        // Update cache
        this.coursesCache.set(courseId, updatedCourse);
      }),
      catchError(error => {
        console.error(`Error updating rating for course ${courseId}:`, error);
        throw error;
      })
    );
  }

  // Delete course
  deleteCourse(courseId: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/courses/${courseId}`).pipe(
      tap(() => {
        // Remove from cache
        this.coursesCache.delete(courseId);
      }),
      catchError(error => {
        console.error(`Error deleting course ${courseId}:`, error);
        throw error;
      })
    );
  }

  // Enrollment methods (assuming you have separate enrollment endpoints)
  enrollCourse(courseId: number, studentId: number): Observable<Enrollment> {
    const enrollment = {
      studentId: studentId,
      courseId: courseId,
      enrolledDate: new Date().toISOString().split('T')[0],
      progress: 0,
      completedLessons: []
    };

    // Adjust this endpoint based on your enrollment controller
    return this.http.post<Enrollment>(`${this.apiUrl}/enrollments`, enrollment).pipe(
      catchError(error => {
        console.error(`Error enrolling student ${studentId} in course ${courseId}:`, error);
        throw error;
      })
    );
  }

  getStudentEnrollments(studentId: number): Observable<Enrollment[]> {
    // Adjust this endpoint based on your enrollment controller
    return this.http.get<Enrollment[]>(`${this.apiUrl}/enrollments/student/${studentId}`).pipe(
      catchError(error => {
        console.error(`Error loading enrollments for student ${studentId}:`, error);
        return of([]);
      })
    );
  }

  // Get course lessons (assuming you have a lessons endpoint)
  getCourseLessons(courseId: number): Observable<Lesson[]> {
    // Adjust this endpoint based on your lessons controller
    return this.http.get<Lesson[]>(`${this.apiUrl}/lessons/course/${courseId}`).pipe(
      catchError(error => {
        console.error(`Error loading lessons for course ${courseId}:`, error);
        return of([]);
      })
    );
  }

  // Clear cache (useful for force refresh)
  clearCache(): void {
    this.coursesCache.clear();
  }

  // Get cache size (for debugging)
  getCacheSize(): number {
    return this.coursesCache.size;
  }
}
