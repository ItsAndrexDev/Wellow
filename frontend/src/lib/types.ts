export type TodoStatus = 'PENDING' | 'IN_PROGRESS' | 'DONE';
export type TodoPriority = 'LOW' | 'MEDIUM' | 'HIGH';

export interface AuthResponse {
    token: string;
    expiresAt: string;
}

export interface User {
    email: string;
}

export interface Todo {
    id: number;
    title: string;
    description?: string;
    status: TodoStatus;
    priority: TodoPriority;
    dueDate?: string;
    createdAt?: string;
    updatedAt?: string;
}