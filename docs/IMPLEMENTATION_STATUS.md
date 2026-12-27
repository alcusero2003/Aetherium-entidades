# Estado de implementación

Versión: 0.6.0 · Minecraft 1.21.4 · Java 21

## Integración
- Catálogo compartido: Zafiriel, Guardián de Mármol, Wyvern de Ceniza y El Devorador del Umbral.
- Comandos administrativos `status`, `list` y `spawn <id>`.
- Etiquetado persistente de prototipos mediante PersistentDataContainer.
- Paper incluye las clases compartidas dentro del JAR.

## Prototipos Paper
| Criatura | Sustituto técnico | Pendiente |
|---|---|---|
| Zafiriel | Zorro ártico | Renderer, geometría conectada, animaciones y vínculo |
| Guardián de Mármol | Gólem de hierro | Modelo, telegráficos y habilidades |
| Wyvern de Ceniza | Phantom grande | Modelo, vuelo dirigido, aliento y picado |
| El Devorador del Umbral | Ravager | Entidad/modelo propio, renderer Fabric, animaciones y pruebas de combate |

## El Devorador del Umbral
- ID `aetherium:devorador_del_umbral`, mundo lógico ASTERION, HOSTILE, BOSS.
- Spawn manual solamente.
- Proxy Ravager: 160 salud, 18 daño base, velocidad 0.34, resistencia al retroceso 0.75.
- Selector de objetivos cada 20 ticks; jugadores en radio de 24 bloques y abandono al superar 30 bloques.
- Fuente de geometría cúbica y textura pixel-art 64x64 incorporadas al repositorio.
- El PNG se materializa en recursos Fabric durante processResources.
- **No se afirma que el modelo personalizado ya se renderice en Minecraft.**

## Pendiente
1. Renderer de entidad Fabric 1.21.4 y sincronización visual Paper/Fabric.
2. UV definitivas y animaciones ejecutables.
3. IA propia de acecho, investigación y embestida (el selector actual es básico).
4. Sonidos y partículas originales.
5. Pruebas reales Paper 1.21.4 + Fabric 1.21.4 y rendimiento con múltiples ejemplares.

No hay aparición automática ni instalación en producción.