# Rompecabezas de Imagen

## 1. Descripción del proyecto
Juego de rompecabezas desarrollado en JavaFX donde el jugador debe ordenar
una imagen dividida en piezas. Las piezas se distribuyen aleatoriamente en
un tablero y el jugador debe moverlas hacia el espacio vacío hasta reconstruir
la imagen original.

**Reglas:**
- Solo se pueden mover piezas adyacentes al espacio vacío
- El juego termina cuando la imagen queda completamente ordenada
- 

---

## 2. Funcionalidades implementadas
- [x] Selección de dificultad (3x3, 4x4, 6x6, 9x9)
- [x] Distribución aleatoria de piezas
- [x] Movimiento de piezas con click del mouse
- [x] Contador de movimientos
- [x] Botón de reinicio
- [ ] Detección de puzzle completo 
- [ ] Aviso al completar 


## 3. Requisitos previos
- Java JDK 17 o superior
- JavaFX SDK 25
- Visual Studio Code 



## 4. Cómo ejecutar el proyecto




## 5. Estructura del proyecto



## 6. Decisiones de diseño
- Se separó la lógica de la imagen en una clase `ManejoImagen` independiente.
- Se usó `WritableImage` con `PixelReader` para recortar las piezas directamente
desde la imagen original.
- El espacio vacío siempre corresponde a la pieza de la esquina inferior derecha
de la imagen original, para poder mostrarla al completar el puzzle.

---

## 7. Autor
**Nombre:** Hosmely Rosa  
**Fecha de entrega:**