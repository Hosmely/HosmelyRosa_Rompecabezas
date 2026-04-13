## Rompecabezas de Imagen

### 1. Descripción del proyecto

Juego de rompecabezas desarrollado en JavaFX donde el jugador debe ordenar

una imagen dividida en piezas. Las piezas se distribuyen aleatoriamente en

un tablero y el jugador debe moverlas hacia el espacio vacío hasta reconstruir

la imagen original.

**Reglas:**

- Solo se pueden mover piezas adyacentes al espacio vacío

- El juego termina cuando la imagen queda completamente ordenada


  

### 2. Funcionalidades implementadas

- [x] Selección de dificultad (3x3, 4x4, 6x6, 9x9)

- [x] Distribución aleatoria de piezas

- [x] Movimiento de piezas con click del mouse

- [x] Contador de movimientos

- [x] Botón de reinicio

- [x] Aviso al completar

- [x] Selección de fotos arrastradas desde archivos para puzzle personalizado

- [x] Se guarda el record de menor cantidad de movimientos

  

### 3. Requisitos previos

- Java JDK 17 o superior

- JavaFX SDK 25

- Visual Studio Code

### 4. Cómo ejecutar el proyecto

1. Clonar el repositorio:
   git clone https://github.com/Hosmely/HosmelyRosa_Rompecabezas.git

2. Abrir la carpeta del proyecto en Visual Studio Code

3. Asegurarse de tener configurado el JavaFX SDK en el entorno.
   En el archivo `.vscode/settings.json` debe estar la ruta a JavaFX:
```json
   {
     "java.project.referencedLibraries": [
       "path/to/javafx-sdk-25/lib/*.jar"
     ]
   }
```

4. Abrir el archivo `App.java`

5. Presionar F5 o haz click en Run and Debug para ejecutar el proyecto
  
  

### 5. Estructura del proyecto

- Clase App.java : Inicializa la pantalla de inicio principal del juego.


- Clase inicioController.java : ES el controlador de Inicio.fxml

- Clase tableroController.java : Es el controlador de Tablero.fxml

- Clase ImagenController.java : Es el controlador de CargarImagen.fxml

- Clase ManejoImagen.java : contienen los metodos principales para manejar, dividir y organizar la imagen en un puzzle.

- Clase ControladorMensajes.java : es el controlador de victoria.fxml (mensaje que aparece al completar el puzzle)


- Folder "fotos" : Contine las fotos utilizadas por predeterminado en el juego y los iconos utilizados en algunas ventanas.

  
  

### 6. Decisiones de diseño

- Se separó la lógica de la imagen en una clase `ManejoImagen` independiente:

	Dentro de manejo Imagen se utilizan `WritableImage` con `PixelReader` para recortar las piezas directamente desde la imagen original. Al ser dividida y asignada a una celda en orden, se utiliza el metodo setUserData() para guardar la posición correcta en la que deben estar as celdas. luego, se randomiza usando Math.Random y una matriz booleana que marque si la posición ya esta ocupada o no. Se crea una imagen separada para tomar la esquina de la foto original que sera usada como espacio vacío que siempre corresponde a la pieza de la esquina inferior derecha de la imagen. Esta parte no es utilizada dentro de la division, ósea, es fija.

- La clase ControladorMensajes.java fue creada con el único propósito de dar un mensaje mas personalizado al jugador completar el juego. (tiene unas imágenes extra)

- ImagenController es lo que recibe la imagen al ser arrastrada y llevada a al cuadro ImageView. Tambien guarda la ruta  de dicha imagen para pasarse a TableroController e inicializar el tablero.

- La clase Scenes fue creada para poder hacer mas funcional reutilizar el codigo al momento de cambiar de escena.


---

### 7. Autor

**Nombre:** Hosmely Rosa Marte

**Fecha de entrega:** 13/4/2026

### Notas
- Al crear un repositorio local del codigo (que viene con un readme), y al luego intentar unificarlo con el repositorio creado en github, hubo conflicto entre ambos. Se borraron los dos, y el readme fue agregado despues :<

- Detalles no corregidos:
   - Al pulsar el boton reinciar, varias veces, el gridPane se agranda(Y aveces vuelve a su tamaño original). Tiene de seguro algo que ver con los constraints y la generacion de la imagen, pero sigue sin resolver.

   - 

