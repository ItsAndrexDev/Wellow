import { writable } from 'svelte/store';
import type { User } from './types';

export const user = writable<User | null>(null);

export function setToken(token: string): void {
    localStorage.setItem('token', token);
}

export function logout(): void {
    localStorage.removeItem('token');
    user.set(null);
}