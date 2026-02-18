
export enum Type {
  
   VIDEO= 'VIDEO', ARTICLE ='ARTICLE', QUIZ='QUIZ', ASSIGNMENT='ASSIGNMENT'
}
export interface Lesson {
  id?: number;
  courseId: number;
  title: string;
  description: string;

  type: Type;   // ← REQUIRED
  content?: string;            // ← REQUIRED for article lessons
  videoUrl?: string;           // ← REQUIRED for video lessons

  duration: number;
  order: number;

  isFree: boolean;             // ← Exists in your backend
  isCompleted?: boolean; 
}