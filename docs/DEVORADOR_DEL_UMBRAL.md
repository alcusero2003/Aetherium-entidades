# El Devorador del Umbral

ID: `aetherium:devorador_del_umbral`  
Tipo: bestia hostil de amenaza jefe.  
Hábitat previsto: laberintos, ruinas subterráneas y zonas de pesadilla.

## Diseño
Bestia baja, ancha y asimétrica; cuatro extremidades delanteras de agarre, dos patas traseras impulsoras, caparazón dorsal quebrado, mandíbula frontal hendida y una hendidura sensorial violeta. No es un humanoide ni un Enderman.

## Estado de integración
- Registrado en el catálogo compartido como `World.ASTERION`, temperamento HOSTILE y amenaza BOSS.
- Comando administrativo: `/aetheriumentities spawn devorador_del_umbral`.
- El servidor Paper usa temporalmente un Ravager etiquetado con PersistentDataContainer como proxy hostil, con 160 de vida, 18 de daño base, velocidad 0.34 y resistencia al retroceso 0.75.
- Un selector acotado revisa cada segundo objetivos jugadores dentro de 24 bloques; limpia el objetivo si se aleja más de 30 bloques.
- No hay aparición automática ni cambios de mundo.
- Fuente de geometría y textura incluidas como recursos de diseño.
- El modelo personalizado y sus animaciones aún no están conectados a un renderer Fabric. El proxy vanilla no representa el aspecto final.

## Pruebas necesarias
Compilar Paper/Fabric con Java 21; probar adquisición y pérdida de objetivo, daño, persistencia, carga/descarga de chunks y rendimiento con varios ejemplares. No instalar en producción hasta probar en servidor Paper 1.21.4 y cliente Fabric 1.21.4.