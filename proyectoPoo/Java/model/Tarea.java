package model;

import enums.EstadoTarea;

public class Tarea {
    private String codigo;
    private String descripcion;
    private int horasEstimadas;
    private int horasReales;
    private EstadoTarea estado;
    private Empleado empleadoAsignado;

    public Tarea(String codigo, String descripcion, int horasEstimadas) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.horasEstimadas = horasEstimadas;
        this.horasReales = 0;
        this.estado = EstadoTarea.PENDIENTE;
        this.empleadoAsignado = null;
    }

    public void imputarHoras(int horas) {
        if (horas > 0) {
            this.horasReales += horas;
        }
    }

    public void asignarEmpleado(Empleado emp) {
        this.empleadoAsignado = emp;
    }

    public double calcularCosteTarea() {
        if (empleadoAsignado == null) {
            return 0.0;
        }
        return empleadoAsignado.calcularCosteJornada(this.horasReales);
    }

    public String getCodigo() { return codigo; }
    public String getDescripcion() { return descripcion; }
    public int getHorasEstimadas() { return horasEstimadas; }
    public int getHorasReales() { return horasReales; }
    public EstadoTarea getEstado() { return estado; }
    public void setEstado(EstadoTarea estado) { this.estado = estado; }
    public Empleado getEmpleadoAsignado() { return empleadoAsignado; }
}
