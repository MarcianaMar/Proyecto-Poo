package model;

import java.util.ArrayList;

public class DesarrolladorSenior extends Empleado {
    private double plusEspecialidad;
    private ArrayList<ProyectoSoftware> listaProyectos;

    public DesarrolladorSenior(String idEmpleado, String nombre, double tarifaHora, boolean disponible, double plusEspecialidad) {
        super(idEmpleado, nombre, tarifaHora, disponible);
        this.plusEspecialidad = plusEspecialidad;
        this.listaProyectos = new ArrayList<>();
    }

    @Override
    public double calcularCosteJornada(int horas) {
        return (this.tarifaHora + this.plusEspecialidad) * horas;
    }

    @Override
    public void mostrarFicha() {
        System.out.println("[Senior] ID: " + idEmpleado + " | Nombre: " + nombre + " | Tarifa: " + tarifaHora + "€/h (+ " + plusEspecialidad + "€ plus)");
    }

    @Override
    public boolean puedeAsignarseAProyecto(int proyectosActuales) {
        return true;
    }

    public void agregarProyecto(ProyectoSoftware proyecto) {
        if (!listaProyectos.contains(proyecto)) {
            listaProyectos.add(proyecto);
        }
    }

    public double getPlusEspecialidad() { return plusEspecialidad; }
    public ArrayList<ProyectoSoftware> getListaProyectos() { return listaProyectos; }
}
