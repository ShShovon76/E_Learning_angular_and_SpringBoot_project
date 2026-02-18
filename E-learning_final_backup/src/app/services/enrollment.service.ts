import { HttpClient, HttpParams } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { catchError, map, Observable, of, switchMap } from 'rxjs';
import { Enrollment } from 'src/models/enrollment.model';


@Injectable({
  providedIn: 'root'
})
export class EnrollmentService {
  private apiUrl = 'http://localhost:8080/api'; // Spring Boot default port

  constructor(private http: HttpClient) {}

  // Check if user is enrolled in a course
  isEnrolled(studentId: number, courseId: number): Observable<boolean> {
    const params = new HttpParams()
      .set('studentId', studentId.toString())
      .set('courseId', courseId.toString());

    return this.http.get<boolean>(`${this.apiUrl}/enrollments/check`, { params }).pipe(
      catchError(error => {
        console.error(`Error checking enrollment for student ${studentId} in course ${courseId}:`, error);
        return of(false);
      })
    );
  }

  // Enroll student in a course
  enrollStudent(studentId: number, courseId: number): Observable<Enrollment> {
    const params = new HttpParams()
      .set('studentId', studentId.toString())
      .set('courseId', courseId.toString());

    return this.http.post<Enrollment>(`${this.apiUrl}/enrollments`, null, { params }).pipe(
      catchError(error => {
        console.error(`Error enrolling student ${studentId} in course ${courseId}:`, error);
        throw error;
      })
    );
  }

  // Get enrollment by ID
  getEnrollmentById(enrollmentId: number): Observable<Enrollment> {
    return this.http.get<Enrollment>(`${this.apiUrl}/enrollments/${enrollmentId}`).pipe(
      catchError(error => {
        console.error(`Error loading enrollment ${enrollmentId}:`, error);
        throw error;
      })
    );
  }

  // Get enrollment by student and course
  getEnrollment(studentId: number, courseId: number): Observable<Enrollment | null> {
    return this.getEnrollmentsByStudent(studentId).pipe(
      map(enrollments => {
        const enrollment = enrollments.find(e => e.courseId === courseId);
        return enrollment || null;
      }),
      catchError(error => {
        console.error(`Error getting enrollment for student ${studentId} in course ${courseId}:`, error);
        return of(null);
      })
    );
  }

  // Get all enrollments for a student
  getEnrollmentsByStudent(studentId: number): Observable<Enrollment[]> {
    return this.http.get<Enrollment[]>(`${this.apiUrl}/enrollments/student/${studentId}`).pipe(
      catchError(error => {
        console.error(`Error loading enrollments for student ${studentId}:`, error);
        return of([]);
      })
    );
  }

  // Get all enrollments for a course
  getEnrollmentsByCourse(courseId: number): Observable<Enrollment[]> {
    return this.http.get<Enrollment[]>(`${this.apiUrl}/enrollments/course/${courseId}`).pipe(
      catchError(error => {
        console.error(`Error loading enrollments for course ${courseId}:`, error);
        return of([]);
      })
    );
  }

  // Get all enrollments
  getAllEnrollments(): Observable<Enrollment[]> {
    return this.http.get<Enrollment[]>(`${this.apiUrl}/enrollments`).pipe(
      catchError(error => {
        console.error('Error loading all enrollments:', error);
        return of([]);
      })
    );
  }

  // Update lesson progress
  updateProgress(enrollmentId: number, lessonId: number, completed: boolean): Observable<Enrollment> {
    const params = new HttpParams()
      .set('lessonId', lessonId.toString())
      .set('completed', completed.toString());

    return this.http.put<Enrollment>(
      `${this.apiUrl}/enrollments/${enrollmentId}/progress`,
      null,
      { params }
    ).pipe(
      catchError(error => {
        console.error(`Error updating progress for enrollment ${enrollmentId}:`, error);
        throw error;
      })
    );
  }

  // Mark lesson complete (alternative method that handles the logic)
  markLessonComplete(enrollmentId: number, lessonId: number, totalLessons: number): Observable<Enrollment> {
    return this.updateProgress(enrollmentId, lessonId, true);
  }

  // Get course progress percentage
  getCourseProgress(enrollmentId: number): Observable<number> {
    return this.http.get<number>(`${this.apiUrl}/enrollments/${enrollmentId}/progress`).pipe(
      catchError(error => {
        console.error(`Error getting progress for enrollment ${enrollmentId}:`, error);
        return of(0);
      })
    );
  }

  // Unenroll student (delete enrollment)
  unenrollStudent(enrollmentId: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/enrollments/${enrollmentId}`).pipe(
      catchError(error => {
        console.error(`Error unenrolling student from enrollment ${enrollmentId}:`, error);
        throw error;
      })
    );
  }

  // Update enrollment (generic update method)
  updateEnrollment(enrollmentId: number, changes: Partial<Enrollment>): Observable<Enrollment> {
    return this.http.put<Enrollment>(`${this.apiUrl}/enrollments/${enrollmentId}`, changes).pipe(
      catchError(error => {
        console.error(`Error updating enrollment ${enrollmentId}:`, error);
        throw error;
      })
    );
  }

  // Helper method to calculate progress (if needed client-side)
  private calculateProgress(completedLessons: number[], totalLessons: number): number {
    if (totalLessons === 0) return 0;
    return Math.round((completedLessons.length / totalLessons) * 100);
  }

  
}
