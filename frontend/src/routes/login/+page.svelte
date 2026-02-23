<script lang="ts">
    import { apiFetch } from '$lib/api';
    import { setToken, user } from '$lib/auth';
    import type { AuthResponse } from '$lib/types';
    import { goto } from '$app/navigation';

    let email: string = '';
    let password: string = '';
    let error: string = '';

    async function login(): Promise<void> {
        try {
            const data = await apiFetch<AuthResponse>('/auth/login', {
                method: 'POST',
                body: JSON.stringify({ email, password })
            });

            setToken(data.token);
            user.set({ email });
            goto('/todos');
        } catch (e: unknown) {
            error = e instanceof Error ? e.message : 'Login failed';
        }
    }
</script>

<h2>Login</h2>

<input bind:value={email} placeholder="Email" />
<input type="password" bind:value={password} placeholder="Password" />

<button on:click={login}>Login</button>

{#if error}
<p style="color:red">{error}</p>
{/if}