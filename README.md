# AETHERIUM-ENTIDADES

Repositorio dedicado exclusivamente a las entidades de los mundos Celestial y Dracónico de AETHERIUM para Minecraft Java 1.21.4.

## Alcance

- Entidades pasivas, neutrales, hostiles y jefes.
- Modelos cúbicos y texturas pixel-art.
- Animaciones, sonidos, atributos, IA, habilidades y botines.
- Datos compartidos entre servidor Paper y cliente Fabric.

## Arquitectura

- `plugin-paper/`: autoridad del servidor para registro, aparición, IA, combate, recompensas y persistencia.
- `mod-fabric/`: presentación cliente de modelos, animaciones, partículas y sonidos.
- `shared-data/`: identificadores, catálogos y definiciones compartidas.
- `assets/`: fuentes de modelos, texturas y audio.
- `docs/`: catálogo, límites de diseño y fichas de criaturas.

## Primer lote de criaturas

1. **Zafiriel** — criatura pasiva rara de los Jardines del Edén.
2. **Guardián de Mármol** — protector hostil de élite de las Ruinas de los Dioses.
3. **Wyvern de Ceniza** — depredador volador hostil de élite de la Cordillera de los Dragones.

Las fichas completas están en `docs/CREATURE_DESIGN_SPECS.md`.

## Compatibilidad y rendimiento

- Minecraft Java 1.21.4.
- Java 21.
- Paper para servidor y Fabric para cliente.
- Prioridad a equipos modestos: IA acotada, partículas moderadas y sin dependencias pesadas obligatorias.
- No exigir GeckoLib por defecto; evaluar primero animación nativa o una solución ligera.
- Mantener geometría Minecraft: formas cúbicas y texturas pixeladas.
- Los sistemas de razas, clases, rangos, clanes y divinidades se integran mediante APIs o canales existentes; no se duplican aquí.

## Autoridad y seguridad de juego

El servidor controla IA, daño, objetivos, aparición, botín y persistencia. El cliente solo presenta los recursos visuales y sonoros. Las criaturas no se habilitarán en mundos de producción hasta completar implementación y pruebas.

Los dioses, dioses olvidados, constelaciones/deidades y dioses demonio no serán entidades físicas, NPCs, mobs ni jefes. Su comunicación pertenece a sistemas de chat, ventanas y lore, fuera del alcance de este lote.

## Versionado y estado

Versión actual: **0.5.0**. Se añadió la fuente pixel-art 64x64 de Zafiriel y una tarea Gradle que la empaqueta como PNG dentro de los recursos Fabric. El modelo geométrico existe como fuente, pero el renderer, las UV definitivas, las animaciones ejecutables y las pruebas dentro de Minecraft siguen pendientes.

Consulta `docs/IMPLEMENTATION_STATUS.md` para distinguir claramente lo implementado de lo pendiente. No hay aparición automática ni instalación en producción.
