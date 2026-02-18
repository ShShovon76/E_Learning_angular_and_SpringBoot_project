import { HttpClient } from '@angular/common/http';
import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { CourseService } from 'src/app/services/courses.service';
import { ProfileService } from 'src/app/services/profile.service';
import { UserService } from 'src/app/services/user.service';
import { Course } from 'src/models/course.model';
import { User } from 'src/models/user.model';

@Component({
  selector: 'app-instructor-profile',
  templateUrl: './instructor-profile.component.html',
  styleUrls: ['./instructor-profile.component.scss']
})
export class InstructorProfileComponent implements OnInit {
  currentUser: any = null;
  editProfileForm!: FormGroup;
  passwordForm!: FormGroup;

  createdCourses: any[] = [];
  isEditing = false;
  isLoading = false;
  activeTab: string = 'profile';
  showSuccessToast = false;
  toastMessage = '';

  constructor(
    private fb: FormBuilder,
    private http: HttpClient,
    private userService: UserService,
    private courseService: CourseService,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.initForms();
    this.loadCurrentUser();
  }

  initForms() {
    this.editProfileForm = this.fb.group({
      name: ['', [Validators.required, Validators.minLength(2)]],
      email: ['', [Validators.required, Validators.email]],
      bio: [''],
      phone: [''],
      location: [''],
      website: ['', Validators.pattern('https?://.+') ],
      twitter: [''],
      linkedin: ['', Validators.pattern('https?://.+')],
      github: [''],
      expertise: [''],
      experience: ['']
    });

    this.passwordForm = this.fb.group({
      currentPassword: ['', []],
      newPassword: ['', [Validators.minLength(6)]],
      confirmPassword: ['', []]
    }, { validators: this.passwordMatchValidator });
  }

  passwordMatchValidator(group: FormGroup) {
    const newPass = group.get('newPassword')?.value;
    const confirmPass = group.get('confirmPassword')?.value;
    return newPass === confirmPass ? null : { passwordMismatch: true };
  }

  loadCurrentUser() {
    const svcUser = this.userService.getCurrentUser();
    const storedUser = localStorage.getItem('currentUser');

    if (svcUser) {
      this.currentUser = svcUser;
      this.afterUserLoaded();
    } else if (storedUser) {
      try {
        this.currentUser = JSON.parse(storedUser);
        // Refresh from server using UserService
        this.userService.getUserById(this.currentUser.id).subscribe({
          next: (u) => {
            this.currentUser = u;
            this.userService.setCurrentUser(u);
            this.afterUserLoaded();
          },
          error: (err) => {
            console.warn('Could not refresh user from API, using stored data', err);
            this.afterUserLoaded();
          }
        });
      } catch {
        console.warn('Invalid localStorage currentUser');
      }
    } else {
      console.warn('No logged-in user found');
    }
  }

  afterUserLoaded() {
    this.patchFormValues();
    if (this.currentUser?.id) {
      // Fixed: Using the correct service method
      this.courseService.getCoursesByInstructor(this.currentUser.id).subscribe({
        next: (courses) => {
          this.createdCourses = courses;
        },
        error: (err) => {
          console.error('Failed to load instructor courses', err);
        }
      });
    }
  }

  patchFormValues() {
    if (!this.currentUser) return;
    this.editProfileForm.patchValue({
      name: this.currentUser.name || '',
      email: this.currentUser.email || '',
      bio: this.currentUser.bio || '',
      phone: this.currentUser.phone || '',
      location: this.currentUser.location || '',
      website: this.currentUser.website || '',
      twitter: this.currentUser.twitter || '',
      linkedin: this.currentUser.linkedin || '',
      github: this.currentUser.github || '',
      expertise: this.currentUser.expertise || '',
      experience: this.currentUser.experience || ''
    });
  }

  toggleEditMode() {
    this.isEditing = !this.isEditing;
    if (this.isEditing) this.patchFormValues();
  }

  cancelEdit() {
    this.isEditing = false;
    this.patchFormValues();
  }

  onEditSubmit() {
    if (this.editProfileForm.invalid || !this.currentUser) return;

    this.isLoading = true;
    const updated = { ...this.currentUser, ...this.editProfileForm.value };

    this.userService.updateUser(this.currentUser.id, updated).subscribe({
      next: (res) => {
        this.currentUser = res;
        this.userService.setCurrentUser(res);
        localStorage.setItem('currentUser', JSON.stringify(res));
        this.isEditing = false;
        this.isLoading = false;
        this.showToast('Profile updated successfully!');
      },
      error: (err) => {
        console.error('Profile update failed', err);
        this.isLoading = false;
        this.showToast('Failed to update profile');
      }
    });
  }

  // Avatar upload - Updated to use UserService
  updateAvatar(event: any) {
    const file = event.target.files?.[0];
    if (!file || !this.currentUser) return;

    const reader = new FileReader();
    reader.onload = () => {
      const avatarBase64 = reader.result as string;

      // Use UserService instead of direct HTTP call
      this.userService.updateUser(this.currentUser.id, { avatar: avatarBase64 }).subscribe({
        next: (res) => {
          this.currentUser.avatar = res.avatar;
          this.userService.setCurrentUser(this.currentUser);
          localStorage.setItem('currentUser', JSON.stringify(this.currentUser));
          this.showToast('Avatar updated!');
        },
        error: (err) => {
          console.error('Avatar upload failed', err);
          this.showToast('Failed to update avatar');
        }
      });
    };
    reader.readAsDataURL(file);
  }

  // Password change
  onPasswordSubmit() {
    if (!this.passwordForm.valid || !this.currentUser) return;

    const currentPasswordInput = this.passwordForm.get('currentPassword')?.value;
    const newPassword = this.passwordForm.get('newPassword')?.value;

    // If stored user has password field, check it; otherwise allow (demo)
    const storedPassword = this.currentUser.password || '';

    if (storedPassword && currentPasswordInput !== storedPassword) {
      this.showToast('Current password is incorrect');
      return;
    }

    const updated = { ...this.currentUser, password: newPassword };

    this.userService.updateUser(this.currentUser.id, updated).subscribe({
      next: (res) => {
        this.currentUser = res;
        this.userService.setCurrentUser(res);
        localStorage.setItem('currentUser', JSON.stringify(res));
        this.passwordForm.reset();
        this.showToast('Password updated successfully');
      },
      error: (err) => {
        console.error('Password update failed', err);
        this.showToast('Failed to update password');
      }
    });
  }

  // Delete course - Updated to use CourseService
  deleteCourse(courseId: number) {
    if (!confirm('Are you sure you want to delete this course? This action cannot be undone.')) return;

    this.courseService.deleteCourse(courseId).subscribe({
      next: () => {
        this.createdCourses = this.createdCourses.filter(c => c.id !== courseId);
        this.showToast('Course deleted');
      },
      error: (err) => {
        console.error('Delete course failed', err);
        this.showToast('Failed to delete course');
      }
    });
  }

  // Navigate to analytics page
  viewAnalytics(courseId: number) {
    this.router.navigate(['/instructor/analytics', courseId]);
  }

  // Navigate to edit course page
  editCourse(courseId: number) {
    this.router.navigate(['/instructor/edit-course', courseId]);
  }

  // Navigate to create course page
  createNewCourse() {
    this.router.navigate(['/instructor/create-course']);
  }

  changeTab(tab: string) {
    this.activeTab = tab;
    this.isEditing = false;
  }

  showToast(message: string) {
    this.toastMessage = message;
    this.showSuccessToast = true;
    setTimeout(() => (this.showSuccessToast = false), 2500);
  }

  goToCourse(courseId: number): void {
    this.router.navigate(['/course', courseId]);
  }

  // Additional helper methods
  getTotalStudents(): number {
    return this.createdCourses.reduce((total, course) => total + (course.students || 0), 0);
  }

  getTotalRating(): number {
    const totalRatings = this.createdCourses.reduce((total, course) => total + (course.rating || 0), 0);
    return this.createdCourses.length > 0 ? totalRatings / this.createdCourses.length : 0;
  }

  getFormattedRating(): string {
    return this.getTotalRating().toFixed(1);
  }

  getCourseCount(): number {
    return this.createdCourses.length;
  }
}