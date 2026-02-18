import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { CourseService } from 'src/app/services/courses.service';
import { EnrollmentService } from 'src/app/services/enrollment.service';
import { UserService } from 'src/app/services/user.service';
import { Course, Level } from 'src/models/course.model';
import { Lesson } from 'src/models/lesson.model';
import { User } from 'src/models/user.model';

@Component({
  selector: 'app-course-details',
  templateUrl: './course-details.component.html',
  styleUrls: ['./course-details.component.scss']
})
export class CourseDetailsComponent implements OnInit {
  course: Course | null = null;
  lessons: Lesson[] = [];
  relatedCourses: Course[] = [];
  isLoading = true;
  instructorCoursesCount = 0;
  totalStudents = 0;
   currentUser: User | null = null;

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private courseService: CourseService,
    private userService: UserService,
     private enrollmentService: EnrollmentService 
  ) {}

  ngOnInit() {
     this.currentUser = this.userService.getCurrentUser(); 
    this.route.paramMap.subscribe(params => {
      const courseId = Number(params.get('id'));
      this.loadCourseDetails(courseId);
    });
  }

  loadCourseDetails(courseId: number) {
    if (isNaN(courseId)) {
      this.router.navigate(['/courses']);
      return;
    }

    this.isLoading = true;

    // Load course details
    this.courseService.getCourse(courseId).subscribe({
      next: (course) => {
        this.course = course;
        this.loadCourseLessons(courseId);
        this.loadRelatedCourses(course);
        this.calculateInstructorStats(course.instructor?.id); // Fixed: access instructor ID from instructor object
        window.scrollTo({ top: 0, behavior: 'smooth' }); 
      },
      error: (error) => {
        console.error('Error loading course:', error);
        this.isLoading = false;
        alert('Course not found. It may have been removed or there might be a connection issue.');
        this.router.navigate(['/courses']);
      }
    });
  }

  loadCourseLessons(courseId: number) {
    this.courseService.getCourseLessons(courseId).subscribe({
      next: (lessons) => {
        this.lessons = lessons.sort((a, b) => a.order - b.order);
        this.isLoading = false;
      },
      error: (error) => {
        console.error('Error loading lessons:', error);
        this.lessons = [];
        this.isLoading = false;
      }
    });
  }

  loadRelatedCourses(currentCourse: Course) {
    this.courseService.getCoursesByCategory(currentCourse.category).subscribe({
      next: (courses) => {
        // Filter out the current course and limit to 3 related courses
        this.relatedCourses = courses
          .filter(course => course.id !== currentCourse.id)
          .slice(0, 3);
      },
      error: (error) => {
        console.error('Error loading related courses:', error);
        this.relatedCourses = [];
      }
    });
  }

  calculateInstructorStats(instructorId: number | undefined) { // Fixed: instructorId can be undefined
    if (!instructorId) {
      this.instructorCoursesCount = 0;
      this.totalStudents = 0;
      return;
    }

    this.courseService.getCoursesByInstructor(instructorId).subscribe({
      next: (courses) => {
        this.instructorCoursesCount = courses.length;
        this.totalStudents = courses.reduce((total, course) => total + (course.students || 0), 0);
      },
      error: (error) => {
        console.error('Error loading instructor stats:', error);
        this.instructorCoursesCount = 0;
        this.totalStudents = 0;
      }
    });
  }

  enrollCourse() {
  const currentUser = this.userService.getCurrentUser();
  
  if (!currentUser) {
    // Redirect to login if user is not authenticated
    this.router.navigate(['/login'], { queryParams: { returnUrl: this.router.url } });
    return;
  }

  if (!this.course) return;

  // Use EnrollmentService instead of CourseService
  this.enrollmentService.enrollStudent(currentUser.id, this.course.id).subscribe({
    next: (enrollment) => {
      console.log('Successfully enrolled in course:', enrollment);
      // Redirect to learning page
      this.router.navigate(['/learning', this.course?.id]);
    },
    error: (error) => {
      console.error('Error enrolling in course:', error);
      
      // More specific error messages
      if (error.status === 409) {
        alert('You are already enrolled in this course!');
        this.router.navigate(['/learning', this.course?.id]);
      } else {
        alert('There was an error enrolling in the course. Please try again.');
      }
    }
  });
}

  getTotalCourseDuration(): number {
    return this.lessons.reduce((total, lesson) => total + (lesson.duration || 0), 0);
  }

  formatDuration(minutes: number): string {
    const hours = Math.floor(minutes / 60);
    const mins = minutes % 60;
    return hours > 0 ? `${hours}h ${mins}m` : `${mins}m`;
  }

  goToCourse(id: number) {
    this.router.navigate(['/course', id]);
  }

  // Helper methods for template
  getLevelDisplayText(level: Level): string {
    switch (level) {
      case Level.BEGINNER: return 'Beginner';
      case Level.INTERMEDIATE: return 'Intermediate';
      case Level.ADVANCED: return 'Advanced';
      default: return level;
    }
  }

  getLevelBadgeClass(level: Level): string {
    switch (level) {
      case Level.BEGINNER: return 'bg-success';
      case Level.INTERMEDIATE: return 'bg-warning';
      case Level.ADVANCED: return 'bg-danger';
      default: return 'bg-secondary';
    }
  }

  // Check if user is enrolled (you might want to implement this)
  isUserEnrolled(): boolean {
    // This would require checking enrollment status from EnrollmentService
    return false;
  }

  // Get completed lessons count (for progress)
  getCompletedLessonsCount(): number {
    return this.lessons.filter(lesson => lesson.isCompleted).length;
  }

  // Get progress percentage
  getProgressPercentage(): number {
    if (this.lessons.length === 0) return 0;
    return Math.round((this.getCompletedLessonsCount() / this.lessons.length) * 100);
  }

  // Check if course is free
  isCourseFree(): boolean {
    return !this.course?.price || this.course.price === 0;
  }

  // Get formatted price
  getFormattedPrice(): string {
    if (this.isCourseFree()) return 'Free';
    return `$${this.course?.price || 0}`;
  }
}