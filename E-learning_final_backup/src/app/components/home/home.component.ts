import { Component, OnInit } from '@angular/core';
import { CourseService } from 'src/app/services/courses.service';
import { Course } from 'src/models/course.model';

@Component({
  selector: 'app-home',
  templateUrl: './home.component.html',
  styleUrls: ['./home.component.scss']
})
export class HomeComponent implements OnInit {
  featuredCourses: Course[] = [];
  isLoading = true;
  errorMessage = '';

  constructor(private courseService: CourseService) {}

  ngOnInit() {
    this.loadFeaturedCourses();
  }

  loadFeaturedCourses() {
    this.isLoading = true;
    this.errorMessage = '';
    
    this.courseService.getFeaturedCourses().subscribe({
      next: (courses) => {
        this.featuredCourses = courses;
        this.isLoading = false;
      },
      error: (error) => {
        console.error('Error loading featured courses:', error);
        this.errorMessage = 'Failed to load featured courses. Please try again later.';
        this.isLoading = false;
        
        // Optional: Load fallback data or cached courses
        this.loadFallbackCourses();
      }
    });
  }

  // Optional: Fallback method for offline scenarios
  private loadFallbackCourses() {
    try {
      const cachedCourses = localStorage.getItem('cached_featured_courses');
      if (cachedCourses) {
        this.featuredCourses = JSON.parse(cachedCourses);
        console.log('Loaded featured courses from cache');
      }
    } catch (error) {
      console.error('Error loading cached courses:', error);
    }
  }

  // Optional: Cache courses for offline use
  private cacheFeaturedCourses(courses: Course[]) {
    try {
      localStorage.setItem('cached_featured_courses', JSON.stringify(courses));
    } catch (error) {
      console.error('Error caching courses:', error);
    }
  }

  // Helper method for template
  hasFeaturedCourses(): boolean {
    return this.featuredCourses.length > 0;
  }

  // Get limited number of courses for display
  getDisplayCourses(): Course[] {
    return this.featuredCourses.slice(0, 6); // Show only first 6 courses
  }

  // Get courses by category (optional)
  getCoursesByCategory(category: string): Course[] {
    return this.featuredCourses.filter(course => course.category === category);
  }
}
