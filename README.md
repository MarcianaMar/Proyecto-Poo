# Proyecto-Poo
Proyecto en Java de Programación Orientada a Objetos para gestionar empleados, proyectos y tareas de DevStudio S.L., aplicando herencia, polimorfismo y diagramas UML de ingeniería directa e inversa[cite: 14, 17].

## Qué hace el proyecto
* Gestiona distintos tipos de empleados (`Empleado` abstracta, `DesarrolladorJunior`, `DesarrolladorSenior` y `ProjectManager`) con sus reglas y costes.
* Controla proyectos y tareas (`ProyectoSoftware`, `Tarea` y `EstadoTarea`), impide que un Junior esté en dos proyectos a la vez y muestra informes por consola.

## Estructura del proyecto
* `Java/enums`: `EstadoTarea.java`[cite: 1, 11]
* `Java/model`: `Empleado.java`, `DesarrolladorJunior.java`, `DesarrolladorSenior.java`, `ProjectManager.java`, `Tarea.java` y `ProyectoSoftware.java`
* `Java/main`: `Main.java`
* Archivos UML (`.puml` e imágenes de diseño inicial e ingeniería inversa)

## Cómo ejecutarlo

### En VS Code
1. Abre la carpeta `proyectoPoo`.
2. Abre `Java/main/Main.java`.
3. Pulsa **Run** o `F5`.

### En terminal
```bash
cd Java
javac -d out enums/*.java model/*.java main/*.java
java -cp out main.Main
```[cite: 1, 2, 3, 4, 5, 6, 7, 8, 11]
