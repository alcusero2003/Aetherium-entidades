# Fichas de diseño — primer lote de criaturas

Versión de diseño: 0.3.0  
Minecraft: Java 1.21.4 · Servidor Paper · Cliente Fabric

Estas fichas definen el comportamiento previsto. No implican que los modelos, la IA o los efectos estén ya implementados en el juego.

## 1. Zafiriel

- **ID:** `aetherium:zafiriel`
- **Nombre visible:** Zafiriel
- **Mundo / hábitat:** Celestial / Jardines del Edén
- **Amenaza:** Rara · **Temperamento:** Pasivo
- **Silueta:** zorrito pequeño de cuatro patas, proporciones cúbicas Minecraft, cola esponjada construida con bloques escalonados y orejas triangulares pixeladas.
- **Materiales y paleta:** pelaje completamente blanco; sombras gris perla; ojos azul hielo; zafiro azul/celeste incrustado en el centro de la frente. La gema es parte de su anatomía visual, no un accesorio intercambiable. Brillo tenue, sin iluminación excesiva.
- **Escala objetivo:** aproximadamente 0.65 bloques de alto y 0.9 de largo.
- **Comportamiento:** deambula cerca de flores y zonas tranquilas; evita amenazas; huye si recibe daño; puede acercarse con cautela a jugadores que no estén atacando. El vínculo, si se incorpora, se gana mediante una interacción de juego definida por servidor, nunca por clics repetidos sin límite.
- **Animaciones:** reposo con respiración y movimiento de orejas; caminar; trotar; sentarse; olfatear; sacudir la cola; sobresalto y huida; dormir.
- **Habilidad distintiva — Destello Zafíreo:** emite un pulso visual corto de partículas azul celeste que revela brevemente puntos de interés cercanos o guía hacia un recurso ambiental. No inflige daño ni revela jugadores a través de paredes.
- **Sonido:** vocalizaciones suaves originales, pasos ligeros y sonido cristalino discreto al activar el destello.
- **Recompensas:** sin botín de gema garantizado; la gema de la frente no se extrae ni se destruye. Recompensas cosméticas o de vínculo se definirán más adelante.
- **Reglas:** no es montura en esta primera etapa; no ataca; no genera recursos de forma automática.

## 2. Guardián de Mármol

- **ID:** `aetherium:guardian_de_marmol`
- **Mundo / hábitat:** Celestial / Ruinas de los Dioses
- **Amenaza:** Élite · **Temperamento:** Hostil
- **Silueta:** guardián alto y ancho, placas de mármol en bloques, hombros macizos, brazos pesados y núcleo luminoso visible en el torso. No representa a ningún dios ni tiene identidad divina.
- **Materiales y paleta:** mármol blanco roto, vetas grises, detalles de oro envejecido y luz azul pálida en las grietas.
- **Escala objetivo:** aproximadamente 2.7 bloques de alto.
- **Comportamiento:** permanece inmóvil como estatua cuando está inactivo; despierta al detectar intrusos dentro de su zona protegida; persigue a corta distancia y regresa a su área si pierde el objetivo.
- **Animaciones:** reposo pétreo; despertar por fragmentos; pasos pesados; golpe descendente; barrido de brazo; bloqueo defensivo; tambaleo; desactivación con caída de fragmentos.
- **Habilidad — Sentencia de Piedra:** golpea el suelo y genera una onda de choque de corto alcance, anunciada con una animación y partículas antes del impacto. Debe poder esquivarse.
- **Habilidad defensiva — Placas Reforzadas:** reduce temporalmente el daño frontal; no es invulnerable y deja expuesto su núcleo durante la recuperación.
- **Sonido:** crujidos de piedra, resonancia grave al despertar, impacto de roca y fragmentación al caer.
- **Recompensas:** fragmentos de mármol y componentes de ruinas sujetos a una tabla de botín configurable; nunca botín divino.
- **Reglas:** no aparece en zonas seguras ni lobbies; no persigue indefinidamente fuera de su región; no invoca dioses ni entidades.

## 3. Wyvern de Ceniza

- **ID:** `aetherium:wyvern_de_ceniza`
- **Mundo / hábitat:** Dracónico / Cordillera de los Dragones
- **Amenaza:** Élite · **Temperamento:** Hostil
- **Silueta:** reptil volador de cuerpo alargado, dos patas traseras, alas membranosas construidas con geometría angular y cola larga. Mantener lectura clara en estilo Minecraft.
- **Materiales y paleta:** escamas gris carbón, vientre gris ceniza, membranas negras con bordes rojo volcánico y ojos ámbar.
- **Escala objetivo:** envergadura aproximada de 5 bloques; cuerpo de 2.2 bloques de largo.
- **Comportamiento:** patrulla rutas aéreas y riscos; planea para ahorrar movimiento; detecta objetivos en su territorio; alterna ataques aéreos con aterrizajes breves. Si pierde al objetivo, vuelve a su ruta.
- **Animaciones:** reposo agazapado; caminar; carrera de despegue; aleteo; planeo; giro; aterrizaje; mordida; coletazo; retroceso y caída.
- **Habilidad — Aliento de Ceniza:** cono corto de partículas y daño de fuego moderado, con aviso visual previo. La nube reduce visibilidad durante un instante, sin cegar permanentemente.
- **Habilidad — Picado Volcánico:** se eleva, marca el área de impacto y desciende en línea; el jugador puede apartarse.
- **Sonido:** rugido áspero, aleteo grave, garras sobre roca, exhalación abrasadora y aterrizaje con polvo.
- **Recompensas:** escamas de ceniza y membrana de wyvern mediante botín configurable; no garantiza objetos raros.
- **Reglas:** vuelo y daño autoritativos del servidor; evitar vuelos infinitos y persecución fuera del territorio. No usar fuego que destruya bloques por defecto.

## Criterios compartidos de implementación

1. El servidor Paper decide IA, daño, objetivos, aparición, botín y persistencia.
2. Fabric se ocupa de modelos, texturas, animaciones, sonidos y partículas; no decide combate.
3. Geometría cúbica y texturas pixel-art. No se requiere GeckoLib: primero evaluar modelos y animaciones nativas o una solución ligera.
4. Toda habilidad tendrá telegráfico visual/sonoro, duración limitada y parámetros configurables.
5. No aparecerán automáticamente en mundos existentes hasta que se implemente y pruebe un sistema de spawn configurable.
6. Los tres diseños deben respetar rendimiento: límites de partículas, IA con objetivos acotados y sin tareas costosas por tick.
7. Las entidades celestiales no representan dioses. Los dioses y demás deidades no serán mobs, NPC físicos ni jefes.
