<script setup lang="ts">
import { onMounted } from 'vue'
import { useBooksStore } from '@/stores/books'
import { BookCategory, BookCategoryLabels } from '@/types'

const booksStore = useBooksStore()

onMounted(() => {
  booksStore.fetchBooks()
})

function clearFilters() {
  booksStore.setSearchQuery('')
  booksStore.setCategory(null)
}
</script>

<template>
  <div class="books-view">
    <div class="container">
      <div class="page-header">
        <h1>📚 Catalogue de Livres</h1>
        <p>Découvrez notre collection de {{ booksStore.books.length }} livres</p>
      </div>

      <!-- Filtres -->
      <div class="filters">
        <div class="search-box">
          <input
            v-model="booksStore.searchQuery"
            type="text"
            placeholder="🔍 Rechercher par titre ou auteur..."
          />
        </div>

        <div class="category-filter">
          <label>Catégorie :</label>
          <select v-model="booksStore.selectedCategory">
            <option value="">Toutes les catégories</option>
            <option
              v-for="(label, key) in BookCategoryLabels"
              :key="key"
              :value="key"
            >
              {{ label }}
            </option>
          </select>
        </div>

        <button v-if="booksStore.searchQuery || booksStore.selectedCategory" @click="clearFilters" class="btn-clear">
          Réinitialiser
        </button>
      </div>

      <!-- Statistiques -->
      <div class="stats">
        <div class="stat-card">
          <div class="stat-value">{{ booksStore.filteredBooks.length }}</div>
          <div class="stat-label">Livres trouvés</div>
        </div>
        <div v-for="(count, category) in booksStore.categoryStats" :key="category" class="stat-card">
          <div class="stat-value">{{ count }}</div>
          <div class="stat-label">{{ BookCategoryLabels[category as string as BookCategory] }}</div>
        </div>
      </div>

      <!-- Loading -->
      <div v-if="booksStore.loading" class="loading">
        Chargement des livres...
      </div>

      <!-- Error -->
      <div v-else-if="booksStore.error" class="error">
        {{ booksStore.error }}
      </div>

      <!-- Liste des livres -->
      <div v-else-if="booksStore.filteredBooks.length > 0" class="books-grid">
        <div v-for="book in booksStore.filteredBooks" :key="(book as any).id" class="book-card">
          <div class="book-cover">
            <span class="book-icon">📖</span>
          </div>
          <div class="book-info">
            <h3 class="book-title">{{ (book as any).title }}</h3>
            <p class="book-author">{{ (book as any).author }}</p>
            <p class="book-category">{{ BookCategoryLabels[(book as any).category as BookCategory] }}</p>
            <p class="book-year">{{ (book as any).publicationYear }}</p>
            <p class="book-price">{{ (book as any).price.toFixed(2) }} €</p>
            <p v-if="(book as any).description" class="book-description">
              {{ (book as any).description.substring(0, 100) }}{{ (book as any).description.length > 100 ? '...' : '' }}
            </p>
            <RouterLink :to="`/books/${(book as any).id}`" class="btn-details">
              Voir détails
            </RouterLink>
          </div>
        </div>
      </div>

      <!-- Aucun résultat -->
      <div v-else class="no-results">
        <p>Aucun livre trouvé avec ces critères.</p>
        <button @click="clearFilters" class="btn-clear">Réinitialiser les filtres</button>
      </div>
    </div>
  </div>
</template>

<style scoped>
.books-view {
  padding: 2rem 0;
}

.page-header {
  text-align: center;
  margin-bottom: 3rem;
}

.page-header h1 {
  font-size: 2.5rem;
  color: #2c3e50;
  margin-bottom: 0.5rem;
}

.page-header p {
  color: #666;
  font-size: 1.125rem;
}

.filters {
  display: flex;
  gap: 1rem;
  margin-bottom: 2rem;
  flex-wrap: wrap;
}

.search-box {
  flex: 1;
  min-width: 250px;
}

.search-box input {
  width: 100%;
  padding: 0.75rem;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 1rem;
}

.search-box input:focus {
  outline: none;
  border-color: #42b983;
}

.category-filter {
  display: flex;
  align-items: center;
  gap: 0.5rem;
}

.category-filter select {
  padding: 0.75rem;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 1rem;
}

.btn-clear {
  padding: 0.75rem 1.5rem;
  background: #f44336;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-weight: 500;
}

.btn-clear:hover {
  background: #d32f2f;
}

.stats {
  display: flex;
  gap: 1rem;
  margin-bottom: 2rem;
  flex-wrap: wrap;
}

.stat-card {
  background: white;
  padding: 1rem;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  text-align: center;
  min-width: 100px;
}

.stat-value {
  font-size: 2rem;
  font-weight: bold;
  color: #42b983;
}

.stat-label {
  font-size: 0.875rem;
  color: #666;
  margin-top: 0.25rem;
}

.loading,
.error {
  text-align: center;
  padding: 3rem;
  font-size: 1.125rem;
}

.error {
  color: #f44336;
}

.books-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
  gap: 1.5rem;
}

.book-card {
  background: white;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  overflow: hidden;
  transition: transform 0.3s, box-shadow 0.3s;
}

.book-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
}

.book-cover {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  padding: 2rem;
  text-align: center;
}

.book-icon {
  font-size: 4rem;
}

.book-info {
  padding: 1.5rem;
}

.book-title {
  font-size: 1.25rem;
  margin-bottom: 0.5rem;
  color: #2c3e50;
}

.book-author {
  color: #666;
  margin-bottom: 0.5rem;
}

.book-category {
  display: inline-block;
  background: #e3f2fd;
  color: #1976d2;
  padding: 0.25rem 0.75rem;
  border-radius: 12px;
  font-size: 0.875rem;
  margin-bottom: 0.5rem;
}

.book-year {
  color: #999;
  font-size: 0.875rem;
  margin-bottom: 0.5rem;
}

.book-price {
  font-size: 1.5rem;
  font-weight: bold;
  color: #42b983;
  margin: 0.75rem 0;
}

.book-description {
  color: #666;
  font-size: 0.875rem;
  line-height: 1.4;
  margin-bottom: 1rem;
}

.btn-details {
  display: inline-block;
  padding: 0.5rem 1rem;
  background: #42b983;
  color: white;
  text-decoration: none;
  border-radius: 4px;
  font-weight: 500;
  transition: background 0.3s;
}

.btn-details:hover {
  background: #359268;
}

.no-results {
  text-align: center;
  padding: 3rem;
  background: white;
  border-radius: 8px;
}

.no-results p {
  font-size: 1.125rem;
  color: #666;
  margin-bottom: 1rem;
}
</style>
