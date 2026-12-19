# Catálogo inicial de entidades

Este catálogo define las criaturas planeadas. Es una especificación de diseño, no indica que ya estén registradas o implementadas como mobs en el juego.

## Islas Celestiales

| ID | Nombre | Tipo | Zona | Rol |
|---|---|---|---|---|
| `aetherium:zafiriel` | Zafiriel | Pasiva | Jardines del Edén | Criatura rara, exploración y vínculo |
| `aetherium:ciervo_auroral` | Ciervo Auroral | Pasiva | Jardines del Edén | Fauna y recurso cosmético |
| `aetherium:buho_de_las_constelaciones` | Búho de las Constelaciones | Neutral | Islas del Firmamento | Vigía nocturno |
| `aetherium:guardian_de_marmol` | Guardián de Mármol | Hostil | Ruinas de los Dioses | Protector de ruinas |
| `aetherium:serafin_caido` | Serafín Caído | Hostil | Abismo Celestial | Enemigo de élite |
| `aetherium:coloso_del_firmamento` | Coloso del Firmamento | Jefe | Catedral del Origen | Jefe de mundo/mazmorra |

## Islas Dracónicas

| ID | Nombre | Tipo | Zona | Rol |
|---|---|---|---|---|
| `aetherium:lagarto_de_brasa` | Lagarto de Brasa | Pasiva | Reino de Ceniza | Fauna común |
| `aetherium:draco_cavernario` | Draco Cavernario | Neutral | Cavernas del Corazón | Guardián territorial |
| `aetherium:wyvern_de_ceniza` | Wyvern de Ceniza | Hostil | Cordillera de los Dragones | Depredador aéreo |
| `aetherium:esqueleto_draconico` | Esqueleto Dracónico | Hostil | Necrópolis de Dragones | No-muerto |
| `aetherium:dragon_ancestral` | Dragón Ancestral | Jefe | Trono del Primer Dragón | Jefe de mundo |
| `aetherium:reina_de_obsidiana` | Reina de Obsidiana | Jefe | Reino de Ceniza | Jefa de mazmorra |

## Límite de poder y temática celestial

- El mundo Celestial no tendrá dioses como entidades, jefes, mobs invocables ni criaturas combatibles.
- La categoría máxima de seres con apariencia o naturaleza celestial serán los ángeles y sus variantes; no habrá entidades que representen dioses ni seres presentados como superiores a ellos.
- Los dioses podrán existir únicamente como referencias de lore, estatuas, templos, escritos, símbolos o historia ambiental, nunca como entidades vivas controladas por el juego.
- Los jefes celestiales serán guardianes, ángeles caídos, serafines o criaturas guardianas, sin atribuirles identidad divina.
- Esta restricción se aplica a modelos, nombres, lore, IA, catálogos, botines y futuras expansiones.

## Reglas de diseño

- Siluetas legibles y geometría cúbica estilo Minecraft.
- Texturas pixel-art con paletas diferenciadas por especie.
- Zafiriel tiene pelaje completamente blanco y un zafiro azul o celeste incrustado en el centro de la frente; el brillo es sutil y la gema forma parte de su diseño.
- Animaciones con estados claros: idle, caminar, correr, atacar, recibir daño, morir y habilidades especiales cuando correspondan.
- IA y daño calculados por el servidor; efectos y renderizado en cliente.
- Cada criatura tendrá atributos, hábitat, comportamiento, drops, sonidos y nivel de amenaza documentados antes de implementarse.
- No usar GeckoLib como dependencia obligatoria por defecto; evaluar primero animación nativa o una solución ligera.
- El catálogo podrá crecer sin alterar identificadores ya publicados.

Consulta `CREATURE_DESIGN_SPECS.md` para las fichas detalladas de Zafiriel, Guardián de Mármol y Wyvern de Ceniza.
