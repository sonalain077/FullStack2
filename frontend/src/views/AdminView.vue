<script setup lang="ts">
import { onMounted } from 'vue'
import { useBooksStore } from '@/stores/books'
import { useAuthStore } from '@/stores/auth'
import { BookCategoryLabels } from '@/types'

const booksStore = useBooksStore()
const authStore = useAuthStore()

onMounted(() => {
  booksStore.fetchBooks()
})

async function handleDelete(id: number) {
  if (!confirm('Êtes-vous sûr de vouloir supprimer ce livre ?')) {
    return
  }

  try {
    await booksStore.deleteBook(id)
  } catch (e) {
    alert('Erreur lors de la suppression')
  }
}
</script>

<template>
  <div class="admin-view">
    <div class="container">
      <div class="page-header">
        <div>
          <h1>🛠️ Administration</h1>
          <p>Gérez votre catalogue de livres</p>
        </div>
        <RouterLink to="/admin/books/new" class="btn-add">
          ➕ Nouveau livre
        </RouterLink>
      </div>

      <div class="stats">
        <div class="stat-card">
          <div class="stat-value">{{ booksStore.books.length }}</div>
          <div class="stat-label">Total de livres</div>
        </div>
        <div v-for="(count, category) in booksStore.categoryStats" :key="category" class="stat-card">
          <div class="stat-value">{{ count }}</div>
          <div class="stat-label">{{ BookCategoryLabels[category] }}</div>
        </div>
      </div>

      <div v-if="booksStore.loading" class="loading">
        Chargement...
      </div>

      <div v-else-if="booksStore.books.length === 0" class="no-books">
        <p>Aucun livre dans le catalogue.</p>
        <RouterLink to="/admin/books/new" class="btn-add">
          Ajouter le premier livre
        </RouterLink>
      </div>

      <div v-else class="books-table">
        <table>
          <thead>
            <tr>
              <th>Titre</th>
              <th>Auteur</th>
              <th>Catégorie</th>
              <th>Année</th>
              <th>Prix</th>
              <th>Actions</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="book in booksStore.books" :key="book.id">
              <td class="title-cell">{{ book.title }}</td>
              <td>{{ book.author }}</td>
              <td>
                <span class="category-badge">
                  {{ BookCategoryLabels[book.category] }}
                </span>
              </td>
              <td>{{ book.publicationYear }}</td>
              <td class="price-cell">{{ book.price.toFixed(2) }} €</td>
              <td class="actions-cell">
                <RouterLink :to="`/books/${book.id}`" class="btn-view" title="Voir">
                  👁️
                </RouterLink>
                <RouterLink :to="`/admin/books/${book.id}/edit`" class="btn-edit" title="Modifier">
                  ✏️
                </RouterLink>
                <button @click="handleDelete(book.id!)" class="btn-delete" title="Supprimer">
                  🗑️
                </button>
              </td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>
  </div>
</template>

<style scoped>
.admin-view {
  padding: 2rem 0;
}

.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 2rem;
  flex-wrap: wrap;
  gap: 1rem;
}

.page-header h1 {
  font-size: 2rem;
  color: #2c3e50;
  margin-bottom: 0.25rem;
}

.page-header p {
  color: #666;
}

.btn-add {
  padding: 0.75rem 1.5rem;
  background: #42b983;
  color: white;
  text-decoration: none;
  border-radius: 4px;
  font-weight: 500;
  transition: background 0.3s;
  display: inline-block;
}

.btn-add:hover {
  background: #359268;
}

.stats {
  display: flex;
  gap: 1rem;
  margin-bottom: 2rem;
  flex-wrap: wrap;
}

.stat-card {
  background: white;
  padding: 1.5rem;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  text-align: center;
  min-width: 120px;
}

.stat-value {
  font-size: 2.5rem;
  font-weight: bold;
  color: #42b983;
}

.stat-label {
  font-size: 0.875rem;
  color: #666;
  margin-top: 0.5rem;
}

.loading {
  text-align: center;
  padding: 3rem;
  font-size: 1.125rem;
}

.no-books {
  text-align: center;
  padding: 3rem;
  background: white;
  border-radius: 8px;
}

.no-books p {
  font-size: 1.125rem;
  color: #666;
  margin-bottom: 1rem;
}

.books-table {
  background: white;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  overflow: hidden;
}

table {
  width: 100%;
  border-collapse: collapse;
}

thead {
  background: #f5f5f5;
}

th {
  padding: 1rem;
  text-align: left;
  font-weight: 600;
  color: #555;
  border-bottom: 2px solid #e0e0e0;
}

td {
  padding: 1rem;
  border-bottom: 1px solid #e0e0e0;
}

tr:hover {
  background: #f9f9f9;
}

.title-cell {
  font-weight: 500;
  color: #2c3e50;
}

.category-badge {
  display: inline-block;
  background: #e3f2fd;
  color: #1976d2;
  padding: 0.25rem 0.75rem;
  border-radius: 12px;
  font-size: 0.875rem;
}

.price-cell {
  font-weight: 500;
  color: #42b983;
}

.actions-cell {
  display: flex;
  gap: 0.5rem;
}

.btn-view,
.btn-edit,
.btn-delete {
  padding: 0.5rem 0.75rem;
  border-radius: 4px;
  border: none;
  cursor: pointer;
  font-size: 1rem;
  transition: all 0.3s;
  text-decoration: none;
  display: inline-block;
}

.btn-view {
  background: #2196f3;
  color: white;
}

.btn-view:hover {
  background: #1976d2;
}

.btn-edit {
  background: #ff9800;
  color: white;
}

.btn-edit:hover {
  background: #f57c00;
}

.btn-delete {
  background: #f44336;
  color: white;
}

.btn-delete:hover {
  background: #d32f2f;
}
</style>
