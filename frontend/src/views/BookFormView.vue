<script setup lang="ts">
import { onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useBooksStore } from '@/stores/books'
import BookForm from '@/components/BookForm.vue'
import type { Book } from '@/types'

const route = useRoute()
const router = useRouter()
const booksStore = useBooksStore()

const bookId = route.params.id ? Number(route.params.id) : null
const isEditMode = bookId !== null

onMounted(async () => {
  if (isEditMode) {
    try {
      await booksStore.fetchBook(bookId!)
    } catch (e) {
      alert('Livre non trouvé')
      router.push('/admin')
    }
  }
})

async function handleSubmit(bookData: Omit<Book, 'id'>) {
  try {
    if (isEditMode) {
      await booksStore.updateBook(bookId!, bookData)
      alert('Livre modifié avec succès')
    } else {
      await booksStore.createBook(bookData)
      alert('Livre créé avec succès')
    }
    router.push('/admin')
  } catch (e: any) {
    alert(e.response?.data?.message || 'Erreur lors de l\'enregistrement')
  }
}

function handleCancel() {
  router.push('/admin')
}
</script>

<template>
  <div class="book-form-view">
    <div class="container">
      <div class="form-header">
        <button @click="handleCancel" class="btn-back">
          ← Retour
        </button>
        <h1>{{ isEditMode ? 'Modifier le livre' : 'Nouveau livre' }}</h1>
      </div>

      <div v-if="isEditMode && booksStore.loading" class="loading">
        Chargement...
      </div>

      <BookForm
        v-else
        :book="isEditMode ? booksStore.currentBook ?? undefined : undefined"
        @submit="handleSubmit"
        @cancel="handleCancel"
      />
    </div>
  </div>
</template>

<style scoped>
.book-form-view {
  padding: 2rem 0;
}

.form-header {
  margin-bottom: 2rem;
}

.btn-back {
  padding: 0.5rem 1rem;
  background: white;
  border: 1px solid #ddd;
  border-radius: 4px;
  cursor: pointer;
  font-size: 1rem;
  margin-bottom: 1rem;
  transition: all 0.3s;
}

.btn-back:hover {
  background: #f5f5f5;
}

.form-header h1 {
  font-size: 2rem;
  color: #2c3e50;
}

.loading {
  text-align: center;
  padding: 3rem;
  font-size: 1.125rem;
}
</style>
