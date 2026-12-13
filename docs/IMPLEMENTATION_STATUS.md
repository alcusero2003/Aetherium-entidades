# Estado de implementación

Versión: 0.3.1 · Minecraft 1.21.4 · Java 21

## Implementado en esta etapa

- Catálogo compartido con IDs estables para Zafiriel, Guardián de Mármol y Wyvern de Ceniza.
- Comando administrativo `/aetheriumentities status`.
- Comando `/aetheriumentities list`.
- Comando `/aetheriumentities spawn <id>` para crear prototipos de servidor.
- Etiquetado persistente de prototipos mediante PersistentDataContainer.

## Sustitutos temporales utilizados

| Criatura | Prototipo técnico | No representa todavía |
|---|---|---|
| Zafiriel | Zorro ártico | Pelaje/textura final, zafiro, animaciones y vínculo |
| Guardián de Mármol | Gólem de hierro | Modelo de mármol, núcleo, telegráficos y habilidades |
| Wyvern de Ceniza | Phantom grande | Modelo de wyvern, vuelo dirigido, aliento y picado |

Estos sustitutos sirven únicamente para verificar integración Paper. No son el resultado final deseado.

## Pendiente

1. Modelos cúbicos y texturas pixel-art propias.
2. Renderizado cliente y animaciones.
3. IA y habilidades definitivas en servidor.
4. Sonidos y partículas.
5. Pruebas en servidor Paper 1.21.4 y cliente Fabric 1.21.4.
6. Spawns configurables por mundo, región y límites de rendimiento.

No hay aparición automática ni instalación en el servidor de producción.
