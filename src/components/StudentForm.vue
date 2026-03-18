<template>
  <div class="form-container">
    <h2>Registro de Alumnos</h2>

    <div v-if="errorMessage" class="alert-error">
      {{ errorMessage }}
    </div>

    <div class="form-group">
      <label>Nombre:</label>
      <input v-model.trim="form.nombre" type="text" />

      <label>Apellidos:</label>
      <input v-model.trim="form.apellidos" type="text" />

      <label>Carrera:</label>
      <select v-model="form.carrera">
        <option value="Sistemas Computacionales">Sistemas Computacionales</option>
        <option value="Ingeniería Civil">Ingeniería Civil</option>
      </select>

      <label>Semestre:</label>
      <select v-model="form.semestre">
        <option value="1">1</option>
        <option value="2">2</option>
        <option value="3">3</option>
      </select>

      <label>Edad:</label>
      <input v-model.number="form.edad" type="number" />

      <label>No. Control:</label>
      <input v-model.trim="form.control" type="text" />

      <div class="button-group">
        <button @click="registrarAlumno">Registrar</button>
        <button @click="limpiarFormulario">Limpiar</button>
      </div>
    </div>

    <table class="data-table">
      <thead>
      <tr>
        <th>Nombre</th>
        <th>Apellidos</th>
        <th>Carrera</th>
        <th>Semestre</th>
        <th>Edad</th>
        <th>Control</th>
      </tr>
      </thead>
      <tbody>
      <tr v-for="student in studentList" :key="student.control">
        <td>{{ student.nombre }}</td>
        <td>{{ student.apellidos }}</td>
        <td>{{ student.carrera }}</td>
        <td>{{ student.semestre }}</td>
        <td>{{ student.edad }}</td>
        <td>{{ student.control }}</td>
      </tr>
      </tbody>
    </table>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue';

// Estado Reactivo del Componente
const API_URL = 'http://localhost:8080/api/students';
const errorMessage = ref('');
const studentList = ref([]);



const form = reactive({
  nombre: '',
  apellidos: '',
  carrera: 'Sistemas Computacionales', // Valores por defecto (equivalente al setSelectedIndex(0))
  semestre: '1',
  edad: null,
  control: ''
});

// Métodos de Acción
const limpiarFormulario = () => {
  form.nombre = '';
  form.apellidos = '';
  form.carrera = 'Sistemas Computacionales';
  form.semestre = '1';
  form.edad = null;
  form.control = '';
  errorMessage.value = '';
};

const cargarAlumnos = async () => {
  try {
    const response = await fetch(API_URL);
    if (response.ok) {
      studentList.value = await response.json();
    }
  } catch (error) {
    errorMessage.value = "Excepción de Red: No se pudo contactar al servidor Java.";
  }
};

const registrarAlumno = async () => {
  // Validación preliminar en el cliente
  if (!form.nombre || !form.apellidos || !form.control) {
    errorMessage.value = "Debe ingresar Nombre, Apellidos y Número de Control.";
    return;
  }
  if (typeof form.edad !== 'number') {
    errorMessage.value = "El campo Edad debe ser un valor numérico entero válido.";
    return;
  }
// 1. Vue serializa el objeto reactivo (form) a formato JSON.
  const payload = JSON.stringify(form);

// 2. Se inicia la solicitud HTTP asíncrona hacia el endpoint de Java.
  const response = await fetch('http://localhost:8080/api/students', {
    method: 'POST', // Verbo HTTP que indica "Creación de recurso"
    headers: {
      'Content-Type': 'application/json' // Contrato de formato de datos
    },
    body: payload
  });

// 3. El hilo de ejecución espera la resolución de Java (ResponseEntity).
  if (response.ok) {
    // El servidor Java procesó la lógica e insertó el dato exitosamente.
  }
  // Transmisión asíncrona de datos al backend
  try {
    const response = await fetch(API_URL, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(form)
    });

    if (response.ok) {
      await cargarAlumnos(); // Sincroniza el modelo de la tabla local con el servidor
      limpiarFormulario();
    } else {
      // Captura de mensajes de error emitidos por la validación del controlador Java
      errorMessage.value = await response.text();
    }
  } catch (error) {
    errorMessage.value = "Error al ejecutar el protocolo HTTP POST.";
  }
};

// Disparador de ciclo de vida (Hook)
onMounted(() => {
  cargarAlumnos();
});
</script>

<style scoped>
/* CSS omitido para enfocar en la lógica y arquitectura de componentes */
.alert-error { color: red; font-weight: bold; margin-bottom: 1rem; }
.data-table { width: 100%; border-collapse: collapse; margin-top: 2rem; }
.data-table th, .data-table td { border: 1px solid #ddd; padding: 8px; }
</style>