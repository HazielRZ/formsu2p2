<template>
  <div id="app-root">
    <header class="app-header">
      <h1>Sistema de Gestión Estudiantil</h1>
    </header>

    <main class="app-content">
      <StudentForm />
    </main>
  </div>
</template>

<script setup>
// Importación estática del módulo ECMAScript que contiene el componente.
// La ruta asume que StudentForm.vue se encuentra en un directorio llamado 'components'.
import StudentForm from './components/StudentForm.vue';

// En este nivel arquitectónico, la lógica es mínima, ya que App.vue
// delega el manejo del estado y los eventos a StudentForm.vue.
</script>

<style>
/* Estilos Globales:
  A diferencia del atributo 'scoped' usado en los componentes hijos,
  los estilos definidos aquí pueden afectar a toda la aplicación,
  similar a la configuración del LookAndFeel o del ContentPane en Swing.
*/
:root {
  --primary-color: #2c3e50;
  --background-color: #f9f9f9;
}

body {
  margin: 0;
  padding: 0;
  background-color: var(--background-color);
  font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
}

#app-root {
  max-width: 900px;
  margin: 0 auto;
  padding: 20px;
}

.app-header {
  text-align: center;
  color: var(--primary-color);
  border-bottom: 2px solid #e2e8f0;
  margin-bottom: 2rem;
  padding-bottom: 1rem;
}

.app-content {
  background: white;
  padding: 2rem;
  border-radius: 8px;
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
}
</style>