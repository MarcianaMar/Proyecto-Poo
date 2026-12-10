package model;

public class DesarrolladorJunior extends Empleado {
    private DesarrolladorSenior tutorAsignado;
    private ProyectoSoftware proyectoAsignado;

    public DesarrolladorJunior(String idEmpleado, String nombre, double tarifaHora, boolean disponible, DesarrolladorSenior tutorAsignado) {
        super(idEmpleado, nombre, tarifaHora, disponible);
        this.tutorAsignado = tutorAsignado;
        this.proyectoAsignado = null;
    }

    @Override
    public void mostrarFicha() {
        String tutor = (tutorAsignado != null) ? tutorAsignado.getNombre() : "Sin tutor";
        System.out.println("[Junior] ID: " + idEmpleado + " | Nombre: " + nombre + " | Tarifa: " + tarifaHora + "€/h | Tutor: " + tutor);
    }

    @Override
    public boolean puedeAsignarseAProyecto(int proyectosActuales) {
        return this.proyectoAsignado == null && proyectosActuales == 0;
    }

    public ProyectoSoftware getProyectoAsignado() { return proyectoAsignado; }
    public void setProyectoAsignado(ProyectoSoftware proyectoAsignado) { this.proyectoAsignado = proyectoAsignado; }
    public DesarrolladorSenior getTutorAsignado() { return tutorAsignado; }
}
