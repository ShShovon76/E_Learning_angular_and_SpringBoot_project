import { Component, OnDestroy, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { Subscription } from 'rxjs';
import { UserService } from 'src/app/services/user.service';
import { User } from 'src/models/user.model';

@Component({
  selector: 'app-navbar',
  templateUrl: './navbar.component.html',
  styleUrls: ['./navbar.component.scss']
})
export class NavbarComponent implements OnInit, OnDestroy {
  currentUser: User | null = null;
  searchQuery: string = '';
  private userSubscription: Subscription;

  constructor(
    private userService: UserService,
    private router: Router
  ) {
    this.userSubscription = this.userService.currentUser$.subscribe(user => {
      this.currentUser = user;
    });
  }

  ngOnInit() {
    this.currentUser = this.userService.getCurrentUser();
  }

  ngOnDestroy() {
    this.userSubscription?.unsubscribe();
  }

  onSearch() {
    if (this.searchQuery.trim()) {
      this.router.navigate(['/courses'], { 
        queryParams: { search: this.searchQuery.trim() } 
      });
      this.searchQuery = '';
    }
  }

  onSearchKeyPress(event: KeyboardEvent) {
    if (event.key === 'Enter') {
      this.onSearch();
    }
  }

  logout() {
    this.userService.logout();
    this.router.navigate(['/login']);
  }

  getUserInitials(): string {
    if (!this.currentUser?.name) return 'U';
    return this.currentUser.name
      .split(' ')
      .map(part => part[0])
      .join('')
      .toUpperCase()
      .slice(0, 2);
  }

  isStudent(): boolean {
    return this.currentUser?.role === 'student';
  }

  isInstructor(): boolean {
    return this.currentUser?.role === 'instructor';
  }

  isAdmin(): boolean {
    return this.currentUser?.role === 'admin';
  }

  isLoggedIn(): boolean {
    return this.userService.isLoggedIn();
  }

  // Safe avatar URL handling
  getSafeAvatarUrl(): string {
    if (!this.currentUser?.avatar) {
      return ''; // Will trigger the fallback
    }
    // You can add additional validation here if needed
    return this.currentUser.avatar;
  }
  handleImageError(event: any) {
  event.target.style.display = 'none';
  // The fallback will automatically show due to ngIf/ngTemplate
}
}
