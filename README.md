# AETHERIUM-ENTIDADES

Repositorio de entidades de los mundos Celestial y Dracónico y criaturas especiales de AETHERIUM para Minecraft Java 1.21.4.

## Arquitectura
- `plugin-paper/`: autoridad del servidor para aparición, IA, combate y persistencia.
- `mod-fabric/`: presentación cliente de modelos, texturas, animaciones, partículas y sonidos.
- `shared-data/`: identificadores y catálogo compartidos.
- `assets/`: fuentes de modelos y texturas.
- `docs/`: fichas y estado real de implementación.

## Criaturas registradas
- Zafiriel — pasiva rara, Jardines del Edén.
- Guardián de Mármol — hostil élite, Ruinas de los Dioses.
- Wyvern de Ceniza — hostil élite, Cordillera de los Dragones.
- **El Devorador del Umbral** — bestia hostil jefe de Asterion; diseño rastrero, caparazón asimétrico y mandíbula hendida.

## El Devorador del Umbral
ID: `aetherium:devorador_del_umbral`  
Prueba manual: `/aetheriumentities spawn devorador_del_umbral`  
La implementación Paper actual usa un Ravager como proxy hostil temporal, etiquetado con PersistentDataContainer y selección acotada de jugadores cercanos. No hay spawn automático. La geometría y textura fuente están en `assets/models/` y `assets/textures/`; el renderer Fabric y animaciones ejecutables aún están pendientes.

## Compatibilidad y seguridad
- Minecraft Java 1.21.4, Java 21, Paper + Fabric.
- IA, objetivos y daño autoritativos del servidor.
- No GeckoLib obligatorio; prioridad a soluciones ligeras.
- Sin aparición automática en mundos existentes.
- Probar en servidor aislado antes de producción.

Consulta `docs/IMPLEMENTATION_STATUS.md` y `docs/DEVORADOR_DEL_UMBRAL.md`.