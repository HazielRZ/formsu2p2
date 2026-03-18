// Importación de la función de fábrica desde el núcleo de Vue
import { createApp } from 'vue';

// Importación del componente raíz que configuramos previamente
import App from './App.vue';

// Creación de la instancia de la aplicación
const app = createApp(App);

// Montaje de la aplicación en el DOM físico
// Todo el ciclo de vida reactivo ocurre dentro de este contenedor
app.mount('#app');