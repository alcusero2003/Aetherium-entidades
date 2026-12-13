# AETHERIUM-ENTIDADES

Repositorio dedicado exclusivamente a las entidades de los mundos Celestial y Dracónico de AETHERIUM para Minecraft Java 1.21.4.

## Alcance

Este repositorio concentra los recursos y la implementación de criaturas:
- Entidades pasivas, neutrales, hostiles y jefes.
- Variantes, monturas y criaturas raras.
- Modelos y texturas cúbicas compatibles con la estética de Minecraft.
- Animaciones, sonidos, atributos, IA, habilidades y botines.
- Datos compartidos para que el servidor Paper conserve la autoridad sobre aparición, combate, recompensas y persistencia.

## Mundos cubiertos

### Celestial
Criaturas de las Islas Celestiales, Jardines del Edén, Ruinas de los Dioses, Islas del Firmamento y regiones corrompidas.

### Dracónico
Criaturas de la Cordillera de los Dragones, Reino de Ceniza, Cavernas del Corazón, Necrópolis de Dragones y territorios del Primer Dragón.

## Arquitectura prevista

- `plugin-paper/`: registro, aparición, IA, combate, botín, jefes y persistencia en Paper 1.21.4.
- `mod-fabric/`: renderizado, modelos, animaciones, partículas y sonidos del cliente Fabric 1.21.4.
- `shared-data/`: identificadores, catálogos y definiciones compartidas.
- `assets/`: fuentes de modelos, texturas y audio.

El plugin mantiene la autoridad del juego. El mod cliente presenta las entidades y sus efectos visuales; no decide resultados de combate ni recompensas.

## Compatibilidad y criterios

- Minecraft Java 1.21.4.
- Java 21.
- Paper para servidor y Fabric para cliente.
- Prioridad a rendimiento y compatibilidad con equipos modestos.
- No exigir GeckoLib ni otra dependencia pesada sin una necesidad demostrada.
- Mantener geometría, proporciones y lectura visual propias de Minecraft: formas cúbicas y texturas pixeladas, no criaturas redondeadas de estilo ajeno.
- Los sistemas de razas, clases, rangos, clanes y divinidades se integran mediante APIs o canales existentes; no se duplican aquí.

## Versionado

La base técnica inicial se encuentra en versión `0.2.0`. Cada actualización funcional incrementará la versión y mantendrá sincronizados los metadatos de los módulos que se publiquen.

## Estado

Base técnica `0.2.0` creada en la rama de desarrollo: módulos Gradle para Paper, Fabric y datos compartidos; catálogo tipado inicial con tres criaturas; comando administrativo de estado; y workflow de compilación y publicación de artefactos. Todavía no hay modelos, texturas, IA, aparición ni combate implementados. La compilación de CI debe confirmarse antes de distribuir los JAR. Los cambios permanecen en la rama de trabajo y no se integran automáticamente en `main`.
