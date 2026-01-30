<script setup lang="ts">
import { onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useBooksStore } from '@/stores/books'
import { useAuthStore } from '@/stores/auth'
import { BookCategoryLabels } from '@/types'

const route = useRoute()
const router = useRouter()
const booksStore = useBooksStore()
const authStore = useAuthStore()

const bookId = Number(route.params.id)

onMounted(async () => {
  try {
    await booksStore.fetchBook(bookId)
  } catch (e) {
    router.push('/books')
  }
})

async function handleDelete() {
  if (!confirm('Êtes-vous sûr de vouloir supprimer ce livre ?')) {
    return
  }

  try {
    await booksStore.deleteBook(bookId)
    router.push('/books')
  } catch (e) {
    alert('Erreur lors de la suppression')
  }
}
</script>

<template>
  <div class="book-detail-view">
    <div class="container">
      <div v-if="booksStore.loading" class="loading">
        Chargement...
      </div>

      <div v-else-if="booksStore.currentBook" class="book-detail">
        <button @click="router.back()" class="btn-back">
          ← Retour
        </button>

        <div class="book-content">
          <div class="book-cover-large">
            <span class="book-icon">📖</span>
          </div>

          <div class="book-main-info">
            <div class="book-header">
              <h1>{{ booksStore.currentBook.title }}</h1>
              <span class="category-badge">
                {{ BookCategoryLabels[booksStore.currentBook.category] }}
              </span>
            </div>

            <div class="book-meta">
              <div class="meta-item">
                <strong>Auteur :</strong> {{ booksStore.currentBook.author }}
              </div>
              <div class="meta-item">
                <strong>ISBN :</strong> {{ booksStore.currentBook.isbn }}
              </div>
              <div class="meta-item">
                <strong>Année :</strong> {{ booksStore.currentBook.publicationYear }}
              </div>
              <div class="meta-item price">
                <strong>Prix :</strong> {{ booksStore.currentBook.price.toFixed(2) }} €
              </div>
            </div>

            <div v-if="booksStore.currentBook.description" class="book-description">
              <h3>Description</h3>
              <p>{{ booksStore.currentBook.description }}</p>
            </div>

            <div v-if="authStore.isAdmin" class="admin-actions">
              <RouterLink :to="`/admin/books/${bookId}/edit`" class="btn-edit">
                ✏️ Modifier
              </RouterLink>
              <button @click="handleDelete" class="btn-delete">
                🗑️ Supprimer
              </button>
            </div>
          </div>
        </div>
      </div>

      <div v-else class="error">
        Livre non trouvé
      </div>
    </div>
  </div>
</template>

<style scoped>
.book-detail-view {
  padding: 2rem 0;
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

.btn-back {
  padding: 0.5rem 1rem;
  background: white;
  border: 1px solid #ddd;
  border-radius: 4px;
  cursor: pointer;
  font-size: 1rem;
  margin-bottom: 2rem;
  transition: all 0.3s;
}

.btn-back:hover {
  background: #f5f5f5;
}

.book-detail {
  background: white;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  overflow: hidden;
}

.book-content {
  display: grid;
  grid-template-columns: 300px 1fr;
  gap: 3rem;
  padding: 2rem;
}

@media (max-width: 768px) {
  .book-content {
    grid-template-columns: 1fr;
  }
}

.book-cover-large {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  padding: 4rem 2rem;
  text-align: center;
  border-radius: 8px;
}

.book-icon {
  font-size: 8rem;
}

.book-main-info {
  display: flex;
  flex-direction: column;
  gap: 2rem;
}

.book-header {
  display: flex;
  align-items: center;
  gap: 1rem;
  flex-wrap: wrap;
}

.book-header h1 {
  font-size: 2rem;
  color: #2c3e50;
  flex: 1;
}

.category-badge {
  background: #e3f2fd;
  color: #1976d2;
  padding: 0.5rem 1rem;
  border-radius: 20px;
  font-weight: 500;
}

.book-meta {
  display: flex;
  flex-direction: column;
  gap: 0.75rem;
  padding: 1.5rem;
  background: #f5f5f5;
  border-radius: 8px;
}

.meta-item {
  display: flex;
  gap: 0.5rem;
  color: #555;
}

.meta-item strong {
  min-width: 80px;
}

.meta-item.price {
  font-size: 1.25rem;
  color: #42b983;
}

.book-description {
  padding: 1.5rem;
  background: #f9f9f9;
  border-left: 4px solid #42b983;
  border-radius: 4px;
}

.book-description h3 {
  margin-bottom: 1rem;
  color: #2c3e50;
}

.book-description p {
  line-height: 1.6;
  color: #555;
}

.admin-actions {
  display: flex;
  gap: 1rem;
  padding-top: 2rem;
  border-top: 1px solid #e0e0e0;
}

.btn-edit,
.btn-delete {
  padding: 0.75rem 1.5rem;
  border-radius: 4px;
  font-weight: 500;
  cursor: pointer;
  border: none;
  font-size: 1rem;
  transition: all 0.3s;
  text-decoration: none;
  display: inline-block;
}

.btn-edit {
  background: #42b983;
  color: white;
}

.btn-edit:hover {
  background: #359268;
}

.btn-delete {
  background: #f44336;
  color: white;
}

.btn-delete:hover {
  background: #d32f2f;
}
</style>
