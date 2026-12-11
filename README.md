# Takion-TapSouls

Es un clicker o tapgame para Android de temática medieval, reune oro, mejora tu daño y pelea contra bosses.

### Cómo empezar

- Abre la app y pulsa **Jugar**.
- La primera vez, escribe tu **nombre de héroe** (hasta 20 caracteres) y confirma.
- Ya estás en la partida, con tu caballero listo para luchar.
- Si tienes otra partida o desas usar otra partida

### Gana oro

- **Toca la pantalla** para golpear. Cada golpe te da **oro**, que verás en el contador de arriba.
- Sigue tocando para acumular oro: es tu moneda para hacerte más fuerte.

### Hazte más fuerte

- Pulsa **Mejoras** para abrir la tienda.
- Compra mejoras con tu oro: tu **daño por golpe aumenta**, y cada mejora cuesta un poco más que la anterior.
- Más daño significa más oro por cada toque. Pulsa **Cerrar** cuando termines.

### Bosses

- Pulsa **Bosses** para desafiar al Demonio. Entrar en combate cuesta **1000 oro**.

- En la pelea:

  - **Toca** para golpear al Demonio y bajarle la vida.
  - El Demonio también te ataca, así que vigila **tu barra de vida y la suya**.

- **Si ganas**, abres un **cofre** con un **38% de probabilidad** de obtener **+8 de daño permanente**.

- **Si pierdes**, vuelves a la partida (el oro de la entrada no se devuelve).

- Puedes vencer al Demonio hasta **3 veces**; luego quedará bloqueado.

### Varios jugadores y ranking

- Desde el menú, **Cambiar usuario** te permite:

  - **Elegir** otro jugador ya creado y seguir su partida.
  - **Crear uno nuevo** desde cero, sin afectar a los demás.

- Cada jugador guarda su progreso por separado.

- En **Ranking** ves a todos los jugadores ordenados por su oro, del que más tiene al que menos.



### Cómo compilar y ejecutar

Los pasos para abrir y correr el proyecto:

- **Clonar / descargar** el repositorio
- **Abrir** la carpeta del proyecto con Android Studio (`File → Open`)
- Esperar a que **Gradle sincronice** (descarga dependencias automáticamente la primera vez)
- **Configurar el SDK** si lo pide: Android Studio crea el `local.properties` con la ruta del SDK de tu equipo (este archivo NO se sube al repo, es propio de cada máquina)
- **Elegir un dispositivo:** un emulador con API 30+ o un móvil conectado por USB
- Pulsar **Run**para compilar e instalar la app
