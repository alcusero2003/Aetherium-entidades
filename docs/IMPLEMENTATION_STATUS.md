# Estado de implementación

Versión: 0.5.0 · Minecraft 1.21.4 · Java 21

## Integración confirmada

- Catálogo compartido con IDs estables para Zafiriel, Guardián de Mármol y Wyvern de Ceniza.
- Comandos administrativos `/aetheriumentities status`, `list` y `spawn <id>`.
- Etiquetado persistente de prototipos mediante PersistentDataContainer.
- Integración Paper + Fabric compilada en CI para 0.4.0 (run 49048624249).
- Los commits de 0.5.0 deben superar CI antes de considerarse compilados o listos para descargar.

## Prototipos temporales Paper

| Criatura | Sustituto técnico | Pendiente |
|---|---|---|
| Zafiriel | Zorro ártico | Renderer, geometría conectada, animaciones, vínculo |
| Guardián de Mármol | Gólem de hierro | Modelo, núcleo, telegráficos y habilidades |
| Wyvern de Ceniza | Phantom grande | Modelo, vuelo dirigido, aliento y picado |

Los sustitutos solo verifican integración de servidor. No son las criaturas finales.

## Zafiriel: modelo y textura

- `assets/models/zafiriel.model.json`: geometría cúbica, jerarquía de partes y blueprints de animación.
- `assets/textures/zafiriel_palette.json`: paleta y especificación del atlas.
- `mod-fabric/src/main/texture-source/zafiriel.png.b64`: fuente pixel-art 64x64.
- El build Fabric decodifica la fuente y empaqueta un PNG normal en `assets/aetherium/textures/entity/zafiriel.png`.
- Pelaje blanco con sombras gris perla; gema azul/celeste incrustada en el centro de la frente.
- Sin GeckoLib ni dependencia externa de animación.

**Límite actual:** la textura ya se genera y se incluye en los recursos procesados del mod, pero el modelo aún no está conectado a un renderer del juego. El atlas es una primera textura de materiales; la asignación UV por cara y el renderer están pendientes. No se afirma que Zafiriel ya se vea como criatura personalizada dentro de Minecraft.

## Próximos pasos técnicos

1. Implementar una identificación de Zafiriel sincronizada entre Paper y Fabric sin reemplazar el aspecto de todos los zorros.
2. Conectar el modelo cúbico a un renderer compatible con Fabric 1.21.4.
3. Asignar UV por cara y pulir la textura de 64x64.
4. Añadir animaciones ligeras y efectos sutiles para el zafiro.
5. Repetir el proceso para Guardián de Mármol y Wyvern de Ceniza.
6. Probar con Paper 1.21.4 y Fabric 1.21.4.

No hay aparición automática ni instalación en el servidor de producción.
