# El Devorador del Umbral — rig y animaciones

Se incorpora un esqueleto jerárquico de 18 huesos en assets/models/devorador_del_umbral.rig.json: raíz, cuerpo, caparazón, cabeza, mandíbulas superior e inferior, hendidura sensorial, espinas, seis extremidades y tres filamentos. Los pivotes están definidos en píxeles de modelo y cada hueso declara su padre.

Los clips de assets/animations/devorador_del_umbral.animation.json cubren idle, crawl, stalk, lunge, attack, hurt y death, con keyframes por hueso.

El módulo Fabric incluye un modelo cúbico jerárquico con huesos separados, pivotes y animación procedural en cliente: respiración en reposo, marcha alternada de seis extremidades, movimiento de mandíbula y filamentos, sacudida al recibir daño y caída al morir. La integración usa un feature renderer de Ravager identificado por el nombre personalizado y no añade GeckoLib.

LÍMITE: el rig y el evaluador ya existen como código, pero todavía falta conectarlos a un renderer Minecraft y sustituir visualmente el proxy Ravager. No se debe considerar el monstruo visualmente terminado ni listo para producción hasta esa integración y una prueba real en cliente Fabric 1.21.4.
