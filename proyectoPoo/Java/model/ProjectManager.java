package model;

import java.util.ArrayList;

public class ProjectManager extends Empleado {
    private double plusGestion;
    private ArrayList<ProyectoSoftware> listaProyectosLiderados;

    public ProjectManager(String idEmpleado, String nombre, double tarifaHora, boolean disponible, double plusGestion) {
        super(idEmpleado, nombre, tarifaHora, disponible);
        this.plusGestion = plusGestion;
        this.listaProyectosLiderados = new ArrayList<>();
    }

    @Override
    public double calcularCosteJornada(int horas) {
        return (this.tarifaHora + this.plusGestion) * horas;
    }

    public void aprobarPresupuesto(ProyectoSoftware proyecto) {
        System.out.println("El Project Manager " + nombre + " ha aprobado el presupuesto de " + proyecto.getPresupuestoMaximo() + "€ para " + proyecto.getNombreProyecto());
    }

    public void evaluarRiesgoProyecto(ProyectoSoftware proyecto) {
        System.out.println("Evaluando riesgos del proyecto: " + proyecto.getNombreProyecto() + " -> Estado controlado.");
    }

    @Override
    public void mostrarFicha() {
        System.out.println("[Project Manager] ID: " + idEmpleado + " | Nombre: " + nombre + " | Tarifa: " + tarifaHora + "€/h (+ " + plusGestion + "€ gestión)");
    }

    @Override
    public boolean puedeAsignarseAProyecto(int proyectosActuales) {
        return true;
    }

    public void agregarProyectoLiderado(ProyectoSoftware proyecto) {
        if (!listaProyectosLiderados.contains(proyecto)) {
            listaProyectosLiderados.add(proyecto);
        }
    }

    public double getPlusGestion() { return plusGestion; }
    public ArrayList<ProyectoSoftware> getListaProyectosLiderados() { return listaProyectosLiderados; }
}
