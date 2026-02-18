import { HttpClient } from '@angular/common/http';
import { Component, ElementRef, OnDestroy, OnInit, ViewChild } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { Chart, registerables  } from 'chart.js';
import { CourseService } from 'src/app/services/courses.service';
import { Course } from 'src/models/course.model';

Chart.register(...registerables);
@Component({
  selector: 'app-instructor-analytics',
  templateUrl: './instructor-analytics.component.html',
  styleUrls: ['./instructor-analytics.component.scss']
})
export class InstructorAnalyticsComponent implements OnInit {
  @ViewChild('performanceChart', { static: false }) chartRef!: ElementRef<HTMLCanvasElement>;

  isLoading = true;
  course: Course | null = null;
  chart!: Chart;
  analyticsData = {
    totalEnrollments: 0,
    completionRate: 0,
    averageRating: 0,
    revenue: 0
  };

  constructor(
    private http: HttpClient,
    private route: ActivatedRoute,
    private courseService: CourseService
  ) {}

  ngOnInit() {
    const courseId = Number(this.route.snapshot.paramMap.get('id'));
    this.loadCourseAnalytics(courseId);
  }

  loadCourseAnalytics(courseId: number) {
    this.isLoading = true;
    
    // Fixed: Using CourseService instead of direct HTTP call
    this.courseService.getCourse(courseId).subscribe({
      next: (course) => {
        this.course = course;
        this.calculateAnalytics(course);
        this.initChart();
        this.isLoading = false;
      },
      error: (error) => {
        console.error('Error loading course analytics:', error);
        this.isLoading = false;
        // Fallback: Try to get course from local storage
        this.loadCourseFromLocalStorage(courseId);
      }
    });
  }

  // Fallback method to load course from local storage
  private loadCourseFromLocalStorage(courseId: number) {
    const storedUser = JSON.parse(localStorage.getItem('currentUser') || '{}');
    if (!storedUser?.id) return;

    const coursesJson = localStorage.getItem(`instructor_${storedUser.id}_courses`);
    if (coursesJson) {
      try {
        const courses: Course[] = JSON.parse(coursesJson);
        const course = courses.find(c => c.id === courseId);
        if (course) {
          this.course = course;
          this.calculateAnalytics(course);
          this.initChart();
          console.log('Loaded course from local storage fallback');
        }
      } catch (error) {
        console.error('Error parsing courses from local storage:', error);
      }
    }
  }

  calculateAnalytics(course: Course) {
    this.analyticsData = {
      totalEnrollments: course.students || 0,
      completionRate: this.calculateCompletionRate(course),
      averageRating: course.rating || 0,
      revenue: (course.price || 0) * (course.students || 0)
    };
  }

  // More realistic completion rate calculation
  private calculateCompletionRate(course: Course): number {
    if (!course.students || course.students === 0) return 0;
    
    // Mock calculation - in real app, this would come from enrollment data
    const baseRate = 70; // 70% base completion rate
    const ratingBonus = (course.rating || 0) * 2; // Higher rating = better completion
    const durationFactor = Math.max(0, 100 - (course.duration || 0) * 5); // Longer courses = lower completion
    
    return Math.min(100, Math.max(0, baseRate + ratingBonus + durationFactor));
  }

  initChart() {
  if (!this.chartRef?.nativeElement) {
    console.warn('Chart element not found');
    return;
  }

  const ctx = this.chartRef.nativeElement.getContext('2d');
  if (!ctx) {
    console.warn('Could not get canvas context');
    return;
  }

  // Destroy existing chart if it exists
  if (this.chart) {
    this.chart.destroy();
  }

  // Generate more realistic data based on course stats
  const chartData = this.generateChartData();

  this.chart = new Chart(ctx, {
    type: 'line',
    data: {
      labels: ['Jan', 'Feb', 'Mar', 'Apr', 'May', 'Jun'],
      datasets: [
        {
          label: 'Enrollments',
          data: chartData.enrollments,
          borderColor: '#4e73df',
          backgroundColor: 'rgba(78, 115, 223, 0.1)',
          fill: true,
          tension: 0.4,
          borderWidth: 2
        },
        {
          label: 'Revenue ($)',
          data: chartData.revenue,
          borderColor: '#1cc88a',
          backgroundColor: 'rgba(28, 200, 138, 0.1)',
          fill: true,
          tension: 0.4,
          borderWidth: 2,
          yAxisID: 'y1' // Use separate y-axis for revenue
        }
      ]
    },
    options: {
      responsive: true,
      maintainAspectRatio: false,
      interaction: {
        mode: 'index',
        intersect: false
      },
      plugins: {
        legend: {
          position: 'bottom',
          labels: {
            padding: 20,
            usePointStyle: true
          }
        },
        tooltip: {
          mode: 'index',
          intersect: false
        }
      },
      scales: {
        x: {
          grid: {
            display: false
          }
        },
        y: {
          type: 'linear',
          display: true,
          position: 'left',
          beginAtZero: true,
          ticks: {
            callback: function(value) {
              return typeof value === 'number' ? value.toLocaleString() : value;
            }
          }
        },
        y1: {
          type: 'linear',
          display: true,
          position: 'right',
          beginAtZero: true,
          grid: {
            drawOnChartArea: false // only want the grid lines for one axis to show up
          },
          ticks: {
            callback: function(value) {
              return '$' + (typeof value === 'number' ? value.toLocaleString() : value);
            }
          }
        }
      }
    }
  });
}

  // Generate chart data based on course statistics
  private generateChartData() {
    const baseEnrollments = this.course?.students || 10;
    const baseRevenue = this.analyticsData.revenue || 1000;
    
    return {
      enrollments: [
        Math.round(baseEnrollments * 0.3),
        Math.round(baseEnrollments * 0.5),
        Math.round(baseEnrollments * 0.7),
        Math.round(baseEnrollments * 0.8),
        Math.round(baseEnrollments * 0.9),
        baseEnrollments
      ],
      revenue: [
        Math.round(baseRevenue * 0.2),
        Math.round(baseRevenue * 0.4),
        Math.round(baseRevenue * 0.6),
        Math.round(baseRevenue * 0.75),
        Math.round(baseRevenue * 0.85),
        baseRevenue
      ]
    };
  }

  // Helper methods for template
  getFormattedRevenue(): string {
    return '$' + this.analyticsData.revenue.toLocaleString();
  }

  getFormattedRating(): string {
    return this.analyticsData.averageRating.toFixed(1);
  }

  getCompletionRateText(): string {
    return this.analyticsData.completionRate + '%';
  }

  getEnrollmentsText(): string {
    return this.analyticsData.totalEnrollments.toLocaleString();
  }

  // Navigation methods
  goBackToDashboard() {
    window.history.back();
  }

  editCourse() {
    if (this.course?.id) {
      // Navigate to edit course page
      // this.router.navigate(['/instructor/edit-course', this.course.id]);
    }
  }

  // Clean up chart on component destroy
  ngOnDestroy() {
    if (this.chart) {
      this.chart.destroy();
    }
  }
}
