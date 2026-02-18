import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { User } from 'src/models/user.model';

@Injectable({
  providedIn: 'root'
})
export class ProfileService {
 private apiUrl = 'http://localhost:8080/api/users';

constructor(private http: HttpClient) {}

  updateProfile(userId: number, data: any) {
  return this.http.put<User>(`${this.apiUrl}/${userId}`, data);
}

changePassword(userId: number, data: any) {
  return this.http.put(`${this.apiUrl}/${userId}/change-password`, data);
}

uploadAvatar(userId: number, avatarUrl: string) {
  return this.http.put<User>(`${this.apiUrl}/${userId}/avatar`, { avatar: avatarUrl });
}

getUserById(userId: number) {
  return this.http.get<User>(`${this.apiUrl}/${userId}`);
}
}
