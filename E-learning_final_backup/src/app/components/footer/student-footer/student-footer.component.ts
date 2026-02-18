import { Component, OnInit } from '@angular/core';
import { EnrollmentService } from 'src/app/services/enrollment.service';
import { UserService } from 'src/app/services/user.service';

@Component({
  selector: 'app-student-footer',
  templateUrl: './student-footer.component.html',
  styleUrls: ['./student-footer.component.scss']
})
export class StudentFooterComponent implements OnInit {
  completedCourses = 0;
  totalEnrolledCourses = 0;
  isLoading = true;

  constructor(
    private userService: UserService,
    private enrollmentService: EnrollmentService
  ) {}

  ngOnInit() {
    const currentUser = this.userService.getCurrentUser();
    if (currentUser && this.userService.isLoggedIn()) {
      this.loadStudentProgress(currentUser.id);
    } else {
      this.isLoading = false;
    }
  }

  loadStudentProgress(studentId: number) {
    // Fixed: Changed to getEnrollmentsByStudent (correct method name)
    this.enrollmentService.getEnrollmentsByStudent(studentId).subscribe({
      next: (enrollments) => {
        this.totalEnrolledCourses = enrollments.length;
        this.completedCourses = enrollments.filter(e => e.progress === 100).length;
        this.isLoading = false;
      },
      error: (error) => {
        console.error('Error loading student progress:', error);
        this.isLoading = false;
        // Set default values on error
        this.completedCourses = 0;
        this.totalEnrolledCourses = 0;
      }
    });
  }

  // Helper method to get motivational message based on progress
  getMotivationalMessage(): string {
    if (this.completedCourses === 0) {
      return "Start your learning journey today!";
    } else if (this.completedCourses < 3) {
      return "Great start! Keep building your skills.";
    } else if (this.completedCourses < 10) {
      return "Amazing progress! You're on a roll.";
    } else {
      return "Learning superstar! Keep inspiring others.";
    }
  }

  // Check if user is logged in (for template conditional display)
  isLoggedIn(): boolean {
    return this.userService.isLoggedIn();
  }

  // Get current user role (for future enhancements)
  getUserRole(): string {
    return this.userService.getCurrentUser()?.role || '';
  }
  getCompletionRate(): number {
  if (this.totalEnrolledCourses === 0) return 0;
  return Math.round((this.completedCourses / this.totalEnrolledCourses) * 100);
}
}