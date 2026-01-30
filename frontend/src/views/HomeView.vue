<script setup lang="ts">
import { useAuthStore } from '@/stores/auth'

const authStore = useAuthStore()
</script>

<template>
  <div class="home-view">
    <div class="container">
      <div class="hero">
        <h1>📚 Bienvenue à la Maison d'Édition</h1>
        <p class="subtitle">Découvrez notre collection de livres exceptionnels</p>
        
        <div class="cta-buttons">
          <RouterLink to="/books" class="btn-primary">
            Parcourir le catalogue
          </RouterLink>
          <RouterLink v-if="authStore.isAdmin" to="/admin" class="btn-secondary">
            Espace Administration
          </RouterLink>
          <RouterLink v-else-if="!authStore.isAuthenticated" to="/login" class="btn-secondary">
            Se connecter
          </RouterLink>
        </div>
      </div>

      <div class="features">
        <div class="feature-card">
          <div class="feature-icon">📖</div>
          <h3>Large Catalogue</h3>
          <p>Découvrez des centaines de livres dans toutes les catégories</p>
        </div>
        <div class="feature-card">
          <div class="feature-icon">🔍</div>
          <h3>Recherche Avancée</h3>
          <p>Trouvez facilement vos livres par titre, auteur ou catégorie</p>
        </div>
        <div class="feature-card">
          <div class="feature-icon">⚡</div>
          <h3>Interface Rapide</h3>
          <p>Application moderne développée avec Vue.js et Spring Boot</p>
        </div>
      </div>

      <div v-if="!authStore.isAuthenticated" class="info-section">
        <h2>Comptes de démonstration</h2>
        <div class="demo-accounts">
          <div class="account-card">
            <h4>👤 Utilisateur</h4>
            <p><strong>Login:</strong> user</p>
            <p><strong>Password:</strong> user123</p>
          </div>
          <div class="account-card">
            <h4>👨‍💼 Administrateur</h4>
            <p><strong>Login:</strong> admin</p>
            <p><strong>Password:</strong> admin123</p>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped>
.home-view {
  padding: 3rem 0;
}

.hero {
  text-align: center;
  padding: 4rem 2rem;
  background: white;
  border-radius: 12px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
  margin-bottom: 3rem;
}

.hero h1 {
  font-size: 3rem;
  color: #2c3e50;
  margin-bottom: 1rem;
}

.subtitle {
  font-size: 1.5rem;
  color: #666;
  margin-bottom: 2rem;
}

.cta-buttons {
  display: flex;
  gap: 1rem;
  justify-content: center;
  flex-wrap: wrap;
}

.btn-primary,
.btn-secondary {
  padding: 1rem 2rem;
  border-radius: 8px;
  font-weight: 600;
  font-size: 1.125rem;
  text-decoration: none;
  transition: all 0.3s;
  display: inline-block;
}

.btn-primary {
  background: #42b983;
  color: white;
}

.btn-primary:hover {
  background: #359268;
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(66, 185, 131, 0.3);
}

.btn-secondary {
  background: white;
  color: #42b983;
  border: 2px solid #42b983;
}

.btn-secondary:hover {
  background: #42b983;
  color: white;
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(66, 185, 131, 0.3);
}

.features {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
  gap: 2rem;
  margin-bottom: 3rem;
}

.feature-card {
  background: white;
  padding: 2rem;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  text-align: center;
  transition: transform 0.3s;
}

.feature-card:hover {
  transform: translateY(-4px);
}

.feature-icon {
  font-size: 4rem;
  margin-bottom: 1rem;
}

.feature-card h3 {
  color: #2c3e50;
  margin-bottom: 0.5rem;
}

.feature-card p {
  color: #666;
  line-height: 1.6;
}

.info-section {
  background: white;
  padding: 3rem;
  border-radius: 12px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
  text-align: center;
}

.info-section h2 {
  color: #2c3e50;
  margin-bottom: 2rem;
}

.demo-accounts {
  display: flex;
  gap: 2rem;
  justify-content: center;
  flex-wrap: wrap;
}

.account-card {
  background: #f5f5f5;
  padding: 2rem;
  border-radius: 8px;
  min-width: 250px;
}

.account-card h4 {
  color: #2c3e50;
  margin-bottom: 1rem;
  font-size: 1.25rem;
}

.account-card p {
  color: #555;
  margin: 0.5rem 0;
}

.account-card strong {
  color: #42b983;
}
</style>
