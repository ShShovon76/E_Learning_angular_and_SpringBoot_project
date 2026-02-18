import { HttpClient } from '@angular/common/http';
import { Component, OnInit } from '@angular/core';
import { NavigationEnd, Router } from '@angular/router';
import { filter } from 'rxjs';
import { CourseService } from 'src/app/services/courses.service';
import { UserService } from 'src/app/services/user.service';
import { Course } from 'src/models/course.model';
import { User } from 'src/models/user.model';

@Component({
  selector: 'app-instructor-dashboard',
  templateUrl: './instructor-dashboard.component.html',
  styleUrls: ['./instructor-dashboard.component.scss']
})
export class InstructorDashboardComponent implements OnInit {
  currentUser: User | null = null;
  myCourses: Course[] = [];
  isLoading = true;
  stats = {
    totalCourses: 0,
    totalStudents: 0,
    totalRevenue: 0,
    averageRating: 0
  };

  recentEnrollments = [
    { studentName: 'John Doe', course: 'Angular Masterclass', date: '2024-01-15', amount: 49.99 },
    { studentName: 'Jane Smith', course: 'JavaScript Fundamentals', date: '2024-01-14', amount: 29.99 },
    { studentName: 'Mike Johnson', course: 'Angular Masterclass', date: '2024-01-13', amount: 49.99 }
  ];

  constructor(
    private userService: UserService,
    private courseService: CourseService,
    private router: Router,
    private http: HttpClient
  ) {}

  ngOnInit() {
    this.currentUser = this.userService.getCurrentUser();
    this.loadDashboardData();
    
    // Reload data when navigating back to dashboard
    this.router.events
      .pipe(filter(event => event instanceof NavigationEnd))
      .subscribe((event: any) => {
        if (event.url === '/instructor') {
          this.loadDashboardData();
        }
      });
  }

  loadDashboardData() {
    if (!this.currentUser) {
      console.log('No current user found');
      this.isLoading = false;
      return;
    }

    console.log('Loading courses for instructor:', this.currentUser.id);

    // Fixed: Using the correct service method
    this.courseService.getCoursesByInstructor(this.currentUser.id).subscribe({
      next: (courses) => {
        console.log('Courses from API:', courses);
        
        // Handle case where API returns empty array but we have local data
        if (courses.length === 0) {
          // Try to get courses from local storage as fallback
          const localCourses = this.getCoursesFromLocalStorage();
          if (localCourses.length > 0) {
            console.log('Using courses from local storage fallback:', localCourses);
            this.myCourses = localCourses;
          } else {
            this.myCourses = [];
          }
        } else {
          this.myCourses = courses;
          // Save to local storage for future fallback
          this.saveCoursesToLocalStorage(courses);
        }
        
        this.calculateStats();
        this.isLoading = false;
      },
      error: (error) => {
        console.error('Error loading courses from API:', error);
        
        // Fallback to local storage on error
        const localCourses = this.getCoursesFromLocalStorage();
        console.log('Using local storage fallback due to error:', localCourses);
        this.myCourses = localCourses;
        this.calculateStats();
        this.isLoading = false;
      }
    });
  }

  /**
   * Get courses from local storage as fallback when API fails
   */
  private getCoursesFromLocalStorage(): Course[] {
    if (!this.currentUser) return [];
    
    const coursesJson = localStorage.getItem(`instructor_${this.currentUser.id}_courses`);
    if (coursesJson) {
      try {
        return JSON.parse(coursesJson);
      } catch (error) {
        console.error('Error parsing courses from local storage:', error);
        return [];
      }
    }
    return [];
  }

  /**
   * Save courses to local storage for fallback scenarios
   */
  private saveCoursesToLocalStorage(courses: Course[]): void {
    if (!this.currentUser) return;
    
    try {
      localStorage.setItem(`instructor_${this.currentUser.id}_courses`, JSON.stringify(courses));
      console.log('Courses saved to local storage for instructor:', this.currentUser.id);
    } catch (error) {
      console.error('Error saving courses to local storage:', error);
    }
  }

  calculateStats() {
    this.stats.totalCourses = this.myCourses.length;
    this.stats.totalStudents = this.myCourses.reduce((sum, course) => sum + (course.students || 0), 0);
    this.stats.totalRevenue = this.myCourses.reduce((sum, course) => sum + ((course.price || 0) * (course.students || 0)), 0);
    this.stats.averageRating = this.myCourses.length > 0 
      ? this.myCourses.reduce((sum, course) => sum + (course.rating || 0), 0) / this.myCourses.length
      : 0;
  }

  createNewCourse() {
    // Fixed: Using router navigation instead of console log
    this.router.navigate(['/instructor/create-course']);
  }

  editCourse(courseId: number) {
    this.router.navigate(['/instructor/edit-course', courseId]);
  }

  previewCourse(courseId: number) {
    // Navigate to the public course view
    this.router.navigate(['/course', courseId]);
  }

  viewAnalytics(courseId: number) {
    this.router.navigate(['/instructor/analytics', courseId]);
  }

  navigateToAnalytics() {
    if (this.myCourses.length > 0) {
      // Navigate to analytics of the first course, or you can create a general analytics page
      this.router.navigate(['/instructor/analytics', this.myCourses[0].id]);
    } else {
      alert('Please create a course first to view analytics.');
    }
  }

  // Fixed: Using CourseService instead of direct HTTP call
  deleteCourse(courseId: number) {
    if (!confirm('Are you sure you want to delete this course?')) {
      return;
    }

    this.courseService.deleteCourse(courseId).subscribe({
      next: () => {
        // Remove from local list
        this.myCourses = this.myCourses.filter(course => course.id !== courseId);
        // Update local storage
        this.saveCoursesToLocalStorage(this.myCourses);
        // Recalculate stats
        this.calculateStats();
        console.log('Course deleted successfully!');
      },
      error: (err) => {
        console.error('Delete failed:', err);
        alert('Failed to delete the course.');
      }
    });
  }

  // Additional helper methods
  getFormattedRevenue(): string {
    return '$' + this.stats.totalRevenue.toFixed(2);
  }

  getFormattedRating(): string {
    return this.stats.averageRating.toFixed(1);
  }

  getTopPerformingCourse(): Course | null {
    if (this.myCourses.length === 0) return null;
    return this.myCourses.reduce((prev, current) => 
      (prev.students || 0) > (current.students || 0) ? prev : current
    );
  }

  getLatestCourse(): Course | null {
    if (this.myCourses.length === 0) return null;
    // Assuming courses have a createdDate property
    return this.myCourses.reduce((prev, current) => 
      new Date(prev.createdDate || '') > new Date(current.createdDate || '') ? prev : current
    );
  }

  // Check if user has courses
  hasCourses(): boolean {
    return this.myCourses.length > 0;
  }

  // Get courses count for display
  getCoursesCount(): number {
    return this.myCourses.length;
  }
}
