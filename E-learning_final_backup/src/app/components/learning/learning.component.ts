import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { CourseService } from 'src/app/services/courses.service';
import { EnrollmentService } from 'src/app/services/enrollment.service';
import { LessonService } from 'src/app/services/lesson.service';
import { Course } from 'src/models/course.model';
import { Enrollment } from 'src/models/enrollment.model';
import { Lesson } from 'src/models/lesson.model';

@Component({
  selector: 'app-learning',
  templateUrl: './learning.component.html',
  styleUrls: ['./learning.component.scss']
})
export class LearningComponent implements OnInit {
  
  course!: Course;
  lessons: Lesson[] = [];
  currentLesson!: Lesson | null;
  enrollment!: Enrollment;

  isLoading = true;
  progress = 0;

  constructor(
    private route: ActivatedRoute,
    private courseService: CourseService,
    private lessonService: LessonService,
    private enrollmentService: EnrollmentService
  ) {}

  ngOnInit(): void {
    const courseId = Number(this.route.snapshot.paramMap.get('id'));
    const user = JSON.parse(localStorage.getItem('currentUser')!);

    this.loadCourse(courseId, user.id);
  }

  // -----------------------------------------------------
  // Load course, lessons, and enrollment
  // -----------------------------------------------------
  loadCourse(courseId: number, studentId: number) {
    this.courseService.getCourse(courseId).subscribe({
      next: course => {
        this.course = course;
        
        // Load lessons separately using the lesson service
        this.lessonService.getLessonsByCourse(courseId).subscribe({
          next: lessons => {
            this.lessons = lessons.sort((a, b) => a.order - b.order);
            this.loadEnrollment(courseId, studentId);
          },
          error: err => console.error("Failed to load lessons", err)
        });
      },
      error: err => console.error("Failed to load course", err)
    });
  }

  loadEnrollment(courseId: number, studentId: number) {
    this.enrollmentService.getEnrollmentsByStudent(studentId).subscribe({
      next: enrollments => {
        const enrollment = enrollments.find(e => e.courseId === courseId);
        
        if (enrollment) {
          this.enrollment = enrollment;
          this.progress = enrollment.progress || 0;

          // Load current lesson based on progress
          this.setCurrentLesson();
        } else {
          // If not enrolled, enroll the student first
          this.enrollStudent(courseId, studentId);
        }

        this.isLoading = false;
      },
      error: err => {
        console.error("Failed to load enrollment", err);
        this.isLoading = false;
      }
    });
  }

  // -----------------------------------------------------
  // Enroll student if not already enrolled
  // -----------------------------------------------------
  enrollStudent(courseId: number, studentId: number) {
    this.enrollmentService.enrollStudent(studentId, courseId).subscribe({
      next: enrollment => {
        this.enrollment = enrollment;
        this.progress = 0;
        this.currentLesson = this.lessons[0] || null;
        console.log('Successfully enrolled in course');
      },
      error: err => console.error("Failed to enroll in course", err)
    });
  }

  // -----------------------------------------------------
  // Set current lesson based on progress
  // -----------------------------------------------------
  setCurrentLesson() {
    // Find the first incomplete lesson
    const completedLessons = this.enrollment.completedLessons || [];
    const nextLesson = this.lessons.find(lesson => 
      !completedLessons.includes(lesson.id!)
    );

    if (nextLesson) {
      this.currentLesson = nextLesson;
    } else if (this.lessons.length > 0) {
      // All lessons completed, show the last lesson
      this.currentLesson = this.lessons[this.lessons.length - 1];
    } else {
      this.currentLesson = null;
    }
  }

  // -----------------------------------------------------
  // Mark lesson completed
  // -----------------------------------------------------
  completeLesson() {
    if (!this.currentLesson || !this.enrollment) return;

    // Update progress using the backend service
    this.enrollmentService.updateProgress(
      this.enrollment.id!,
      this.currentLesson.id!,
      true
    ).subscribe({
      next: updatedEnrollment => {
        this.enrollment = updatedEnrollment;
        
        // Get updated progress
        this.enrollmentService.getCourseProgress(this.enrollment.id!).subscribe({
          next: progress => {
            this.progress = progress;
            
            // Move to next lesson
            this.goToNextLesson();
          },
          error: err => console.error("Failed to get updated progress", err)
        });
      },
      error: err => console.error("Failed to update lesson progress", err)
    });
  }

  // -----------------------------------------------------
  // Navigate to next lesson
  // -----------------------------------------------------
  goToNextLesson() {
    if (!this.currentLesson) return;

    const currentIndex = this.lessons.findIndex(l => l.id === this.currentLesson!.id);
    
    if (currentIndex < this.lessons.length - 1) {
      this.currentLesson = this.lessons[currentIndex + 1];
    } else {
      // Course completed
      this.currentLesson = null;
      console.log('Course completed!');
    }
  }

  // -----------------------------------------------------
  // Navigate to previous lesson
  // -----------------------------------------------------
  goToPreviousLesson() {
    if (!this.currentLesson) return;

    const currentIndex = this.lessons.findIndex(l => l.id === this.currentLesson!.id);
    
    if (currentIndex > 0) {
      this.currentLesson = this.lessons[currentIndex - 1];
    }
  }

  // -----------------------------------------------------
  // Select lesson from sidebar
  // -----------------------------------------------------
  openLesson(lesson: Lesson) {
    this.currentLesson = lesson;
  }

  // -----------------------------------------------------
  // Check if lesson is completed
  // -----------------------------------------------------
  isLessonCompleted(lesson: Lesson): boolean {
    return this.enrollment?.completedLessons?.includes(lesson.id!) || false;
  }

  // -----------------------------------------------------
  // Get completed lessons count
  // -----------------------------------------------------
  getCompletedLessonsCount(): number {
    return this.enrollment?.completedLessons?.length || 0;
  }

  // -----------------------------------------------------
  // Check if course is completed
  // -----------------------------------------------------
  isCourseCompleted(): boolean {
    return this.progress >= 100;
  }
}
