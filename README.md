CRUDUsuarios

Aplicación full-stack que integra Spring Boot en el backend y React en el frontend para consumir datos de la API pública randomuser.me y mostrarlos en un dashboard gráfico.

🚀 Tecnologías utilizadas

Backend

Java 17+

Spring Boot (REST API)

Maven (gestión de dependencias)

RestTemplate para consumir APIs externas

Configuración CORS para permitir solicitudes desde el frontend

Frontend

React 18+

react-scripts para compilación y arranque

Axios para llamadas HTTP

Recharts para visualización de datos

Bootstrap para estilos responsivos

📂 Estructura del proyecto

crudusuarios/                # Backend Spring Boot
 └── src/main/java/com/tuempresa/crudusuarios
     ├── CrudusuariosApplication.java
     └── controller/UsuarioController.java

crudusuarios-ui/             # Frontend React
 └── src/
     ├── App.js
     ├── components/Dashboard.js
     └── services/api.js

🔧 Instalación y ejecución

Backend

cd crudusuarios
mvn spring-boot:run

El servidor se levanta en http://localhost:8080.

Frontend

cd crudusuarios-ui
npm install
npm start

El servidor se levanta en http://localhost:3000.

🔎 Flujo de datos

React (Axios) → hace una solicitud GET a /api/external/usuarios-random.

Spring Boot → recibe la petición, llama a randomuser.me y devuelve el JSON.

React (Dashboard) → procesa res.data.results y lo pasa al gráfico.

Recharts → dibuja las barras con los nombres y edades.

📊 Funcionalidad principal

El backend expone un endpoint que devuelve usuarios aleatorios.

El frontend consume esos datos y los muestra en un gráfico de barras:

Eje X → nombres de los usuarios.

Eje Y → edades.

Si no hay datos, se muestra el mensaje: “No hay datos disponibles”.

✅ Estado actual

Backend responde correctamente en http://localhost:8080/api/external/usuarios-random.

Frontend compila y muestra el dashboard.

Con CORS habilitado, el gráfico se renderiza con los datos.

📌 Objetivo del proyecto

Demostrar integración Java/Spring Boot + React.

Consumir datos externos y mostrarlos en un dashboard visual.

Aprender a manejar problemas comunes: dependencias, errores de compilación, CORS, estructura de datos.

📜 Licencia

Este proyecto se distribuye bajo licencia MIT.