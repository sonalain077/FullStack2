<script setup lang="ts">
import { RouterLink, RouterView } from 'vue-router'
import { useAuthStore } from '@/stores/auth'

const authStore = useAuthStore()

// Vérifier l'authentification au chargement
authStore.checkAuth()

function handleLogout() {
  authStore.logout()
}
</script>

<template>
  <div class="app">
    <header class="app-header">
      <div class="container">
        <div class="header-content">
          <RouterLink to="/" class="logo">
            📚 Maison d'Édition
          </RouterLink>
          
          <nav class="main-nav">
            <RouterLink to="/">Accueil</RouterLink>
            <RouterLink to="/books">Livres</RouterLink>
            <RouterLink v-if="authStore.isAdmin" to="/admin">Administration</RouterLink>
            <a href="/cv.pdf" target="_blank" class="btn-cv">📄 Mon CV</a>
          </nav>

          <div class="auth-section">
            <template v-if="authStore.isAuthenticated">
              <span class="username">👤 {{ authStore.username }}</span>
              <span v-if="authStore.isAdmin" class="badge">Admin</span>
              <button @click="handleLogout" class="btn-logout">Déconnexion</button>
            </template>
            <template v-else>
              <RouterLink to="/login" class="btn-login">Connexion</RouterLink>
            </template>
          </div>
        </div>
      </div>
    </header>

    <main class="app-main">
      <RouterView />
    </main>

    <footer class="app-footer">
      <div class="container">
        <p>&copy; 2026 Maison d'Édition - TP3 Full Stack Vue.js / Spring Boot</p>
      </div>
    </footer>
  </div>
</template>

<style>
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

body {
  font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, Oxygen, Ubuntu, Cantarell, sans-serif;
  background-color: #f5f5f5;
  color: #333;
}

.app {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
}

.container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 1rem;
  width: 100%;
}

.app-header {
  background: white;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  position: sticky;
  top: 0;
  z-index: 100;
}

.header-content {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 1rem 0;
  gap: 2rem;
}

.logo {
  font-size: 1.5rem;
  font-weight: bold;
  color: #2c3e50;
  text-decoration: none;
  white-space: nowrap;
}

.logo:hover {
  color: #42b983;
}

.main-nav {
  display: flex;
  gap: 1.5rem;
  flex: 1;
}

.main-nav a {
  color: #666;
  text-decoration: none;
  font-weight: 500;
  transition: color 0.3s;
}

.main-nav a:hover {
  color: #42b983;
}

.main-nav a.router-link-active {
  color: #42b983;
}

.auth-section {
  display: flex;
  align-items: center;
  gap: 1rem;
}

.username {
  font-weight: 500;
  color: #555;
}

.badge {
  background: #42b983;
  color: white;
  padding: 0.25rem 0.5rem;
  border-radius: 4px;
  font-size: 0.75rem;
  font-weight: bold;
}

.btn-login,
.btn-logout {
  padding: 0.5rem 1rem;
  border-radius: 4px;
  font-weight: 500;
  transition: all 0.3s;
  cursor: pointer;
  border: none;
  font-size: 1rem;
  text-decoration: none;
  display: inline-block;
}

.btn-login {
  background: #42b983;
  color: white;
}

.btn-login:hover {
  background: #359268;
}

.btn-logout {
  background: #f44336;
  color: white;
}

.btn-logout:hover {
  background: #d32f2f;
}

.app-main {
  flex: 1;
  padding: 2rem 0;
}

.app-footer {
  background: white;
  padding: 2rem 0;
  margin-top: 4rem;
  border-top: 1px solid #e0e0e0;
  text-align: center;
  color: #666;
}

.btn-cv {
  background-color: #42b983;
  color: white !important; /* Important pour écraser la couleur grise par défaut */
  padding: 0.4rem 0.8rem;
  border-radius: 4px;
  text-decoration: none;
  font-weight: bold;
  transition: background 0.3s;
  display: inline-flex;
  align-items: center;
  gap: 5px;
}

.btn-cv:hover {
  background-color: #359268;
  color: white;
}
</style>
