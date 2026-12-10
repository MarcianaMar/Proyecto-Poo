package main;

import enums.EstadoTarea;
import model.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== INICIANDO SISTEMA DE GESTIÓN DEVSTUDIO S.L. ===\n");

        ProjectManager pm = new ProjectManager("PM-01", "Laura Gómez", 45.0, true, 15.0);
        DesarrolladorSenior senior = new DesarrolladorSenior("DEV-S01", "Carlos Ruiz", 35.0, true, 10.0);
        DesarrolladorJunior junior1 = new DesarrolladorJunior("DEV-J01", "Ana Martín", 18.0, true, senior);
        DesarrolladorJunior junior2 = new DesarrolladorJunior("DEV-J02", "David López", 18.0, true, senior);

        pm.mostrarFicha();
        senior.mostrarFicha();
        junior1.mostrarFicha();
        junior2.mostrarFicha();
        System.out.println();

        ProyectoSoftware proyectoAlfa = new ProyectoSoftware("Proyecto Alfa", "Banco Atlántico", 15000.0, pm);
        ProyectoSoftware proyectoBeta = new ProyectoSoftware("Proyecto Beta", "Clínica Salud", 10000.0, pm);

        System.out.println("--- Asignando Senior y PM a ambos proyectos ---");
        proyectoAlfa.agregarEmpleado(pm);
        proyectoAlfa.agregarEmpleado(senior);

        proyectoBeta.agregarEmpleado(pm);
        proyectoBeta.agregarEmpleado(senior);
        System.out.println();

        System.out.println("--- Asignando Desarrolladores Junior ---");
        proyectoAlfa.agregarEmpleado(junior1);
        proyectoBeta.agregarEmpleado(junior2);

        System.out.println("\nIntentando asignar a " + junior1.getNombre() + " también al Proyecto Beta:");
        proyectoBeta.agregarEmpleado(junior1);
        System.out.println();

        Tarea t1 = new Tarea("T-101", "Diseño de arquitectura base", 20);
        t1.asignarEmpleado(senior);
        t1.imputarHoras(18);
        t1.setEstado(EstadoTarea.FINALIZADA);

        Tarea t2 = new Tarea("T-102", "Desarrollo de interfaz usuario", 30);
        t2.asignarEmpleado(junior1);
        t2.imputarHoras(15);
        t2.setEstado(EstadoTarea.EN_PROCESO);

        proyectoAlfa.agregarTarea(t1);
        proyectoAlfa.agregarTarea(t2);

        Tarea t3 = new Tarea("T-201", "Configuración de base de datos", 25);
        t3.asignarEmpleado(junior2);
        t3.imputarHoras(10);
        t3.setEstado(EstadoTarea.EN_PROCESO);

        proyectoBeta.agregarTarea(t3);

        System.out.println("=== INFORMES EJECUTIVOS ===");
        proyectoAlfa.generarInforme();
        System.out.println();
        proyectoBeta.generarInforme();
    }
}
