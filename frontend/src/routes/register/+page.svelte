<script lang="ts">
    import { apiFetch } from '$lib/api';
    import { goto } from '$app/navigation';

    let username: string = '';
    let password: string = '';
    let confirmPassword: string = '';
    let error: string = '';

    async function register(): Promise<void> {
        if (password !== confirmPassword) {
            error = 'Passwords do not match';
            return;
        }

        try {
            await apiFetch<void>('/auth/register', {
                method: 'POST',
                body: JSON.stringify({ username, password })
            });

            goto('/login');
        } catch (e: unknown) {
            error = e instanceof Error ? e.message : 'Registration failed';
        }
    }
</script>

<h2>Register</h2>

<input bind:value={username} placeholder="Username" />
<input type="password" bind:value={password} placeholder="Password" />
<input type="password" bind:value={confirmPassword} placeholder="Confirm Password" />

<button on:click={register}>Register</button>

{#if error}
<p style="color:red">{error}</p>
{/if}