<script>
    import { user, logout } from '$lib/auth';
    import { goto } from '$app/navigation';
</script>

<nav>
    <a href="/">Home</a>
    <a href="/todos">Todos</a>

    {#if $user}
        <button on:click={() => { logout(); goto('/'); }}>
            Logout
        </button>
    {:else}
        <a href="/login">Login</a>
        <a href="/register">Register</a>
    {/if}
</nav>

<slot />

<style>
nav {
    display: flex;
    gap: 1rem;
    padding: 1rem;
    background: #222;
    color: white;
}
a, button {
    color: white;
    background: none;
    border: none;
    cursor: pointer;
}
</style>