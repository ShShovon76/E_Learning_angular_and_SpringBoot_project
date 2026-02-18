import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { CourseService } from 'src/app/services/courses.service';
import { Course, Level } from 'src/models/course.model';

@Component({
  selector: 'app-edit-course',
  templateUrl: './edit-course.component.html',
  styleUrls: ['./edit-course.component.scss']
})
export class EditCourseComponent implements OnInit {
  course: Course | null = null;
  isLoading = true;
  isUpdating = false;

  // Form model - matching CourseRequestDTO structure
  courseData = {
    title: '',
    description: '',
    category: '',
    level: Level.BEGINNER, // Use the enum directly
    price: 0,
    duration: 0,
    thumbnail: '',
    isFeatured: false,
    requirements: [''],
    learningObjectives: ['']
  };

  categories = ['Web Development', 'Programming', 'Data Science', 'Design', 'Business', 'Marketing'];
  
  // Use the enum values with display labels
  levels = [
    { value: Level.BEGINNER, label: 'Beginner' },
    { value: Level.INTERMEDIATE, label: 'Intermediate' },
    { value: Level.ADVANCED, label: 'Advanced' }
  ];

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private courseService: CourseService
  ) {}

  ngOnInit() {
    const courseId = Number(this.route.snapshot.paramMap.get('id'));
    this.loadCourse(courseId);
  }

  loadCourse(courseId: number) {
    this.courseService.getCourse(courseId).subscribe({
      next: (course) => {
        this.course = course;
        // Initialize form with course data
        this.courseData = {
          title: course.title || '',
          description: course.description || '',
          category: course.category || '',
          level: course.level || Level.BEGINNER, // Use enum default
          price: course.price || 0,
          duration: course.duration || 0,
          thumbnail: course.thumbnail || '',
          isFeatured: course.isFeatured || false,
          requirements: course.requirements?.length ? [...course.requirements] : [''],
          learningObjectives: course.learningObjectives?.length ? [...course.learningObjectives] : ['']
        };
        this.isLoading = false;
      },
      error: (error) => {
        console.error('Error loading course:', error);
        this.isLoading = false;
        this.router.navigate(['/instructor']);
      }
    });
  }

  updateCourse() {
    if (!this.course) return;

    this.isUpdating = true;

    // Filter out empty requirements and objectives
    const filteredData = {
      ...this.courseData,
      requirements: this.courseData.requirements.filter(req => req.trim() !== ''),
      learningObjectives: this.courseData.learningObjectives.filter(obj => obj.trim() !== '')
    };

    this.courseService.updateCourse(this.course.id, filteredData).subscribe({
      next: (updatedCourse) => {
        this.course = updatedCourse;
        this.isUpdating = false;
        alert('Course updated successfully!');
        this.router.navigate(['/instructor']);
      },
      error: (error) => {
        console.error('Error updating course:', error);
        this.isUpdating = false;
        alert('Error updating course. Please try again.');
      }
    });
  }

  addRequirement() {
    this.courseData.requirements.push('');
  }

  removeRequirement(index: number) {
    if (this.courseData.requirements.length > 1) {
      this.courseData.requirements.splice(index, 1);
    }
  }

  addLearningObjective() {
    this.courseData.learningObjectives.push('');
  }

  removeLearningObjective(index: number) {
    if (this.courseData.learningObjectives.length > 1) {
      this.courseData.learningObjectives.splice(index, 1);
    }
  }

  cancelEdit() {
    this.router.navigate(['/instructor']);
  }

  // Helper method to get level display text
  getLevelDisplayText(level: Level): string {
    const levelObj = this.levels.find(l => l.value === level);
    return levelObj ? levelObj.label : level;
  }

  // Track by functions for better performance
  trackByIndex(index: number): number {
    return index;
  }

  // Handle thumbnail URL change
  onThumbnailChange(event: any) {
    const file = event.target.files?.[0];
    if (file) {
      const reader = new FileReader();
      reader.onload = (e: any) => {
        this.courseData.thumbnail = e.target.result;
      };
      reader.readAsDataURL(file);
    }
  }

  // Validate form before submission
  isFormValid(): boolean {
    return !!(
      this.courseData.title?.trim() &&
      this.courseData.description?.trim() &&
      this.courseData.category?.trim() &&
      this.courseData.level &&
      this.courseData.price >= 0 &&
      this.courseData.duration > 0
    );
  }

  // Handle array input changes
  onRequirementChange(index: number, value: string) {
    this.courseData.requirements[index] = value;
  }

  onLearningObjectiveChange(index: number, value: string) {
    this.courseData.learningObjectives[index] = value;
  }
}
