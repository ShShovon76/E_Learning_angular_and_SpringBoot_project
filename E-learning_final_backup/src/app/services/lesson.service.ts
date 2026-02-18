import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { catchError, map, Observable, of } from 'rxjs';
import { Lesson } from 'src/models/lesson.model';

@Injectable({
  providedIn: 'root'
})
export class LessonService {
  private apiUrl = 'http://localhost:8080/api'; // Spring Boot default port

  constructor(private http: HttpClient) {}

  // Get single lesson by ID
  getLesson(lessonId: number): Observable<Lesson> {
    return this.http.get<Lesson>(`${this.apiUrl}/lessons/${lessonId}`).pipe(
      catchError(error => {
        console.error(`Error loading lesson ${lessonId}:`, error);
        throw error;
      })
    );
  }

  // Get all lessons for a course
  getLessonsByCourse(courseId: number): Observable<Lesson[]> {
    return this.http.get<Lesson[]>(`${this.apiUrl}/lessons/course/${courseId}`).pipe(
      catchError(error => {
        console.error(`Error loading lessons for course ${courseId}:`, error);
        return of([]);
      })
    );
  }

  // Get all lessons
  getAllLessons(): Observable<Lesson[]> {
    return this.http.get<Lesson[]>(`${this.apiUrl}/lessons`).pipe(
      catchError(error => {
        console.error('Error loading all lessons:', error);
        return of([]);
      })
    );
  }

  // Create a new lesson
  createLesson(lessonData: any): Observable<Lesson> {
    return this.http.post<Lesson>(`${this.apiUrl}/lessons`, lessonData).pipe(
      catchError(error => {
        console.error('Error creating lesson:', error);
        throw error;
      })
    );
  }

  // Update an existing lesson
  updateLesson(lessonId: number, lessonData: any): Observable<Lesson> {
    return this.http.put<Lesson>(`${this.apiUrl}/lessons/${lessonId}`, lessonData).pipe(
      catchError(error => {
        console.error(`Error updating lesson ${lessonId}:`, error);
        throw error;
      })
    );
  }

  // Update lesson progress (you might need to adjust this based on your backend)
  updateLessonProgress(lessonId: number, isCompleted: boolean): Observable<Lesson> {
    // This depends on how your backend handles progress updates
    // You might need to create a separate endpoint for progress
    return this.http.put<Lesson>(`${this.apiUrl}/lessons/${lessonId}`, {
      isCompleted: isCompleted
    }).pipe(
      catchError(error => {
        console.error(`Error updating lesson progress ${lessonId}:`, error);
        throw error;
      })
    );
  }

  // Delete a lesson
  deleteLesson(lessonId: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/lessons/${lessonId}`).pipe(
      catchError(error => {
        console.error(`Error deleting lesson ${lessonId}:`, error);
        throw error;
      })
    );
  }

  // Reorder lessons for a course
  reorderLessons(courseId: number, lessonIdsInOrder: number[]): Observable<void> {
    return this.http.put<void>(
      `${this.apiUrl}/lessons/course/${courseId}/reorder`,
      lessonIdsInOrder
    ).pipe(
      catchError(error => {
        console.error(`Error reordering lessons for course ${courseId}:`, error);
        throw error;
      })
    );
  }

  // Get next lesson in sequence
  getNextLesson(currentLessonOrder: number, courseId: number): Observable<Lesson | null> {
    return this.getLessonsByCourse(courseId).pipe(
      map(lessons => {
        // Sort lessons by order and find the next one
        const sortedLessons = lessons.sort((a, b) => a.order - b.order);
        const nextLesson = sortedLessons.find(lesson => lesson.order > currentLessonOrder);
        return nextLesson || null;
      }),
      catchError(error => {
        console.error(`Error getting next lesson for course ${courseId}:`, error);
        return of(null);
      })
    );
  }

  // Get previous lesson in sequence
  getPreviousLesson(currentLessonOrder: number, courseId: number): Observable<Lesson | null> {
    return this.getLessonsByCourse(courseId).pipe(
      map(lessons => {
        // Sort lessons by order and find the previous one
        const sortedLessons = lessons.sort((a, b) => b.order - a.order); // descending order
        const previousLesson = sortedLessons.find(lesson => lesson.order < currentLessonOrder);
        return previousLesson || null;
      }),
      catchError(error => {
        console.error(`Error getting previous lesson for course ${courseId}:`, error);
        return of(null);
      })
    );
  }

  // Get lesson by course and order
  getLessonByOrder(courseId: number, order: number): Observable<Lesson | null> {
    return this.getLessonsByCourse(courseId).pipe(
      map(lessons => {
        const lesson = lessons.find(l => l.order === order);
        return lesson || null;
      }),
      catchError(error => {
        console.error(`Error getting lesson by order ${order} for course ${courseId}:`, error);
        return of(null);
      })
    );
  }
}
