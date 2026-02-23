<script lang="ts">
    import { onMount } from 'svelte';
    import { apiFetch } from '$lib/api';
    import type { Todo } from '$lib/types';
    import { goto } from '$app/navigation';

    let todos: Todo[] = [];
    let newTitle: string = '';
    let error: string = '';

    async function loadTodos(): Promise<void> {
        try {
            todos = await apiFetch<Todo[]>('/todos');
        } catch {
            goto('/login');
        }
    }

    async function addTodo(): Promise<void> {
        const todo = await apiFetch<Todo>('/todos', {
            method: 'POST',
            body: JSON.stringify({
                title: newTitle,
                status: 'PENDING',
                priority: 'MEDIUM'
            })
        });

        todos = [...todos, todo];
        newTitle = '';
    }

    async function deleteTodo(id: number): Promise<void> {
        await apiFetch<void>(`/todos/${id}`, {
            method: 'DELETE'
        });

        todos = todos.filter(t => t.id !== id);
    }

    onMount(loadTodos);
</script>

<h2>Your Todos</h2>

<input bind:value={newTitle} placeholder="New task..." />
<button on:click={addTodo}>Add</button>

<ul>
    {#each todos as todo}
        <li>
            {todo.title} ({todo.status})
            <button on:click={() => deleteTodo(todo.id)}>X</button>
        </li>
    {/each}
</ul>

{#if error}
<p style="color:red">{error}</p>
{/if}