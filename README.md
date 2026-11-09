# Menus Android

Práctica **Los cinco menús de Android** (Unidad III · Semana 9)
Asignatura: Desarrollo de Aplicaciones Móviles · UTXJ

**Nombre:** Rubén Morales Reyes
**Matrícula:** 250854
**Equipo:** TICI TEAM

Proyecto en Kotlin con Views (Empty Views Activity), paquete `com.utxicotepec.menusandroid`, minSdk 26.
Una pantalla de inicio con cinco botones y una hoja por cada tipo de menú.

## Menús implementados

| Hoja | Menú | Archivo de menú | Qué hace |
|---|---|---|---|
| 1 | Menú de opciones | `menu_hoja1.xml` | Icono de Buscar visible en la barra; Compartir y Ajustes en los tres puntos. Cada opción escribe su nombre en pantalla. |
| 2 | Grupos y activables | `menu_hoja2.xml` | Grupo de selección única (`checkableBehavior="single"`) para ordenar y una opción activable "Mostrar fotos". |
| 3 | Contextual flotante | `menu_hoja3.xml` | Al dejar presionado un elemento de la lista sale el menú flotante (Editar, Copiar, Eliminar). El toque corto no hace nada. |
| 4 | Modo de acción contextual | `menu_hoja4.xml` | Al dejar presionado un elemento, la barra se reemplaza por otra con la X a la izquierda y tres acciones con icono. Al elegir una, la barra desaparece. |
| 5 | Menú emergente | `menu_hoja5.xml` | `PopupMenu` anclado al botón "Abrir menú", se despliega justo debajo de él. |

Todos los textos están en `res/values/strings.xml`.

## Capturas

| Hoja 1 | Hoja 2 | Hoja 3 |
|---|---|---|
| ![Hoja 1](capturas/hoja1_opciones.png) | ![Hoja 2](capturas/hoja2_grupos.png) | ![Hoja 3](capturas/hoja3_contextual.png) |

| Hoja 4 | Hoja 5 |
|---|---|
| ![Hoja 4](capturas/hoja4_accion.png) | ![Hoja 5](capturas/hoja5_emergente.png) |
