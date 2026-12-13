# Estado de implementación

Versión: 0.4.0 · Minecraft 1.21.4 · Java 21

## Integración confirmada

- Catálogo compartido con IDs estables para Zafiriel, Guardián de Mármol y Wyvern de Ceniza.
- Comandos administrativos `/aetheriumentities status`, `list` y `spawn <id>`.
- Etiquetado persistente de prototipos mediante PersistentDataContainer.
- Compilación conjunta Paper + Fabric verificada en GitHub Actions para el commit `3026896900b6c97d51c6c03a682d1df8ab0bebe6` (run 49047857413).
- Artefacto CI generado: `aetherium-entidades-3026896900b6c97d51c6c03a682d1df8ab0bebe6`.

## Prototipos temporales Paper

| Criatura | Sustituto técnico | Pendiente |
|---|---|---|
| Zafiriel | Zorro ártico | Modelo, textura, zafiro, animaciones y vínculo |
| Guardián de Mármol | Gólem de hierro | Modelo, núcleo, telegráficos y habilidades |
| Wyvern de Ceniza | Phantom grande | Modelo, vuelo dirigido, aliento y picado |

Los sustitutos solo verifican integración de servidor. No son las criaturas finales.

## Fuente geométrica inicial: Zafiriel

- `assets/models/zafiriel.model.json`: volúmenes cúbicos, jerarquía de partes y blueprint de animaciones.
- `assets/textures/zafiriel_palette.json`: paleta blanca/perla y azul zafiro, con distribución UV prevista.
- Pelaje completamente blanco; sombras gris perla discretas.
- Zafiro azul/celeste incrustado en el centro de la frente.
- Estética Minecraft cúbica, sin GeckoLib ni dependencias de animación externas.

**Importante:** estos archivos son fuentes de diseño geométrico y paleta. Todavía no son un `.bbmodel`, PNG final, renderer Fabric ni entidad personalizada visible dentro del juego.

## Próximos pasos técnicos

1. Convertir la fuente geométrica a un modelo compatible con el renderer de Fabric 1.21.4.
2. Crear el atlas PNG 64x64 y asignar UV definitivas.
3. Implementar sincronización de identidad servidor-cliente y renderer.
4. Añadir animaciones ligeras y efectos de la gema.
5. Repetir el proceso para Guardián de Mármol y Wyvern de Ceniza.
6. Probar en servidor Paper 1.21.4 y cliente Fabric 1.21.4.

No hay aparición automática ni instalación en el servidor de producción.
