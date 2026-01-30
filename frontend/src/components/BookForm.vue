<script setup lang="ts">
import { useValidation, validationRules } from '@/composables/useValidation'
import type { Book, BookCategory } from '@/types'
import { BookCategoryLabels } from '@/types'

const props = defineProps<{
  book?: Book // Si fourni, mode édition
}>()

const emit = defineEmits<{
  submit: [book: Omit<Book, 'id'>]
  cancel: []
}>()

const currentYear = new Date().getFullYear()

const { formData, errors, touched, handleBlur, handleInput, validateAll, isValid } =
  useValidation(
    {
      title: props.book?.title || '',
      author: props.book?.author || '',
      isbn: props.book?.isbn || '',
      price: props.book?.price || 0,
      description: props.book?.description || '',
      category: props.book?.category || '' as BookCategory,
      publicationYear: props.book?.publicationYear || currentYear
    },
    {
      title: [
        validationRules.required(),
        validationRules.minLength(2),
        validationRules.maxLength(200)
      ],
      author: [
        validationRules.required(),
        validationRules.minLength(2),
        validationRules.maxLength(100)
      ],
      isbn: [
        validationRules.required(),
        validationRules.isbn()
      ],
      price: [
        validationRules.required(),
        validationRules.positiveNumber()
      ],
      description: [
        validationRules.maxLength(1000)
      ],
      category: [
        validationRules.required('Sélectionnez une catégorie')
      ],
      publicationYear: [
        validationRules.required(),
        validationRules.year(1800, currentYear)
      ]
    }
  )

function handleSubmit() {
  if (validateAll()) {
    emit('submit', { ...formData })
  }
}
</script>

<template>
  <form @submit.prevent="handleSubmit" class="book-form">
    <h2>{{ props.book ? 'Modifier le livre' : 'Nouveau livre' }}</h2>

    <!-- Titre -->
    <div class="form-group">
      <label for="title">Titre *</label>
      <input
        id="title"
        v-model="formData.title"
        type="text"
        @blur="handleBlur('title')"
        @input="handleInput('title')"
        :class="{ 'error': touched.title && errors.title }"
      />
      <span v-if="touched.title && errors.title" class="error-message">
        {{ errors.title }}
      </span>
    </div>

    <!-- Auteur -->
    <div class="form-group">
      <label for="author">Auteur *</label>
      <input
        id="author"
        v-model="formData.author"
        type="text"
        @blur="handleBlur('author')"
        @input="handleInput('author')"
        :class="{ 'error': touched.author && errors.author }"
      />
      <span v-if="touched.author && errors.author" class="error-message">
        {{ errors.author }}
      </span>
    </div>

    <!-- ISBN -->
    <div class="form-group">
      <label for="isbn">ISBN *</label>
      <input
        id="isbn"
        v-model="formData.isbn"
        type="text"
        placeholder="978-XXXXXXXXXX"
        @blur="handleBlur('isbn')"
        @input="handleInput('isbn')"
        :class="{ 'error': touched.isbn && errors.isbn }"
      />
      <span v-if="touched.isbn && errors.isbn" class="error-message">
        {{ errors.isbn }}
      </span>
    </div>

    <!-- Prix -->
    <div class="form-group">
      <label for="price">Prix (€) *</label>
      <input
        id="price"
        v-model.number="formData.price"
        type="number"
        step="0.01"
        min="0"
        @blur="handleBlur('price')"
        @input="handleInput('price')"
        :class="{ 'error': touched.price && errors.price }"
      />
      <span v-if="touched.price && errors.price" class="error-message">
        {{ errors.price }}
      </span>
    </div>

    <!-- Catégorie -->
    <div class="form-group">
      <label for="category">Catégorie *</label>
      <select
        id="category"
        v-model="formData.category"
        @blur="handleBlur('category')"
        @change="handleInput('category')"
        :class="{ 'error': touched.category && errors.category }"
      >
        <option value="">-- Sélectionnez une catégorie --</option>
        <option
          v-for="(label, key) in BookCategoryLabels"
          :key="key"
          :value="key"
        >
          {{ label }}
        </option>
      </select>
      <span v-if="touched.category && errors.category" class="error-message">
        {{ errors.category }}
      </span>
    </div>

    <!-- Année de publication -->
    <div class="form-group">
      <label for="publicationYear">Année de publication *</label>
      <input
        id="publicationYear"
        v-model.number="formData.publicationYear"
        type="number"
        :min="1800"
        :max="currentYear"
        @blur="handleBlur('publicationYear')"
        @input="handleInput('publicationYear')"
        :class="{ 'error': touched.publicationYear && errors.publicationYear }"
      />
      <span v-if="touched.publicationYear && errors.publicationYear" class="error-message">
        {{ errors.publicationYear }}
      </span>
    </div>

    <!-- Description -->
    <div class="form-group">
      <label for="description">
        Description
        <span class="char-counter">
          {{ formData.description.length }} / 1000
        </span>
      </label>
      <textarea
        id="description"
        v-model="formData.description"
        rows="5"
        @blur="handleBlur('description')"
        @input="handleInput('description')"
        :class="{ 'error': touched.description && errors.description }"
      ></textarea>
      <span v-if="touched.description && errors.description" class="error-message">
        {{ errors.description }}
      </span>
    </div>

    <!-- Boutons -->
    <div class="form-actions">
      <button
        type="submit"
        class="btn-primary"
        :disabled="!isValid"
      >
        {{ props.book ? 'Modifier' : 'Créer' }}
      </button>
      <button
        type="button"
        class="btn-secondary"
        @click="emit('cancel')"
      >
        Annuler
      </button>
    </div>
  </form>
</template>

<style scoped>
.book-form {
  max-width: 600px;
  margin: 0 auto;
  padding: 2rem;
  background: white;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
}

.book-form h2 {
  margin-bottom: 1.5rem;
  color: #333;
}

.form-group {
  margin-bottom: 1.5rem;
}

.form-group label {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 0.5rem;
  font-weight: 500;
  color: #555;
}

.char-counter {
  font-size: 0.875rem;
  color: #888;
  font-weight: normal;
}

.form-group input,
.form-group select,
.form-group textarea {
  width: 100%;
  padding: 0.75rem;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 1rem;
  transition: border-color 0.3s;
}

.form-group input:focus,
.form-group select:focus,
.form-group textarea:focus {
  outline: none;
  border-color: #4CAF50;
}

.form-group input.error,
.form-group select.error,
.form-group textarea.error {
  border-color: #f44336;
}

.error-message {
  display: block;
  margin-top: 0.25rem;
  font-size: 0.875rem;
  color: #f44336;
}

.form-actions {
  display: flex;
  gap: 1rem;
  margin-top: 2rem;
}

.btn-primary,
.btn-secondary {
  flex: 1;
  padding: 0.75rem 1.5rem;
  border: none;
  border-radius: 4px;
  font-size: 1rem;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.3s;
}

.btn-primary {
  background-color: #4CAF50;
  color: white;
}

.btn-primary:hover:not(:disabled) {
  background-color: #45a049;
}

.btn-primary:disabled {
  background-color: #ccc;
  cursor: not-allowed;
}

.btn-secondary {
  background-color: #f5f5f5;
  color: #333;
}

.btn-secondary:hover {
  background-color: #e0e0e0;
}
</style>
