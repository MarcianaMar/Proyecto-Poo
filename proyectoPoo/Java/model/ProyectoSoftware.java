package model;

import enums.EstadoTarea;
import java.util.ArrayList;

public class ProyectoSoftware {
    private String nombreProyecto;
    private String cliente;
    private double presupuestoMaximo;
    private ProjectManager managerResponsable;
    private ArrayList<Empleado> equipoTrabajo;
    private ArrayList<Tarea> listaTareas;

    public ProyectoSoftware(String nombreProyecto, String cliente, double presupuestoMaximo, ProjectManager managerResponsable) {
        this.nombreProyecto = nombreProyecto;
        this.cliente = cliente;
        this.presupuestoMaximo = presupuestoMaximo;
        this.managerResponsable = managerResponsable;
        this.equipoTrabajo = new ArrayList<>();
        this.listaTareas = new ArrayList<>();
        
        if (managerResponsable != null) {
            managerResponsable.agregarProyectoLiderado(this);
        }
    }

    public boolean agregarEmpleado(Empleado emp) {
        if (emp instanceof DesarrolladorJunior) {
            DesarrolladorJunior junior = (DesarrolladorJunior) emp;
            int proyectosActuales = (junior.getProyectoAsignado() != null) ? 1 : 0;
            
            if (!junior.puedeAsignarseAProyecto(proyectosActuales)) {
                System.out.println("[ALERTA] El Desarrollador Junior " + junior.getNombre() + 
                                   " ya esta asignado a '" + junior.getProyectoAsignado().getNombreProyecto() + 
                                   "'. No puede asignarse a '" + this.nombreProyecto + "'.");
                return false;
            }
            junior.setProyectoAsignado(this);
        } else if (emp instanceof DesarrolladorSenior) {
            ((DesarrolladorSenior) emp).agregarProyecto(this);
        } else if (emp instanceof ProjectManager) {
            ((ProjectManager) emp).agregarProyectoLiderado(this);
        }

        if (!equipoTrabajo.contains(emp)) {
            equipoTrabajo.add(emp);
            System.out.println("[OK] " + emp.getNombre() + " anadido correctamente al proyecto '" + this.nombreProyecto + "'.");
        }
        return true;
    }

    public void agregarTarea(Tarea tarea) {
        listaTareas.add(tarea);
    }

    public double calcularCosteTotal() {
        double total = 0.0;
        for (Tarea t : listaTareas) {
            total += t.calcularCosteTarea();
        }
        return total;
    }

    public double calcularProgreso() {
        if (listaTareas.isEmpty()) return 0.0;
        int finalizadas = 0;
        for (Tarea t : listaTareas) {
            if (t.getEstado() == EstadoTarea.FINALIZADA) {
                finalizadas++;
            }
        }
        return (finalizadas * 100.0) / listaTareas.size();
    }

    public void generarInforme() {
        double costeActual = calcularCosteTotal();
        System.out.println("=========================================");
        System.out.println("INFORME DE PROYECTO: " + nombreProyecto.toUpperCase());
        System.out.println("Cliente: " + cliente);
        System.out.println("Project Manager: " + (managerResponsable != null ? managerResponsable.getNombre() : "No asignado"));
        System.out.println("Equipo asignado (" + equipoTrabajo.size() + " miembros):");
        for (Empleado e : equipoTrabajo) {
            System.out.println("  - " + e.getNombre() + " (" + e.getClass().getSimpleName() + ")");
        }
        System.out.println("Tareas registradas: " + listaTareas.size() + " | Progreso: " + String.format("%.1f", calcularProgreso()) + "%");
        System.out.println("Presupuesto Maximo: " + presupuestoMaximo + " EUR | Coste Acumulado: " + costeActual + " EUR");
        if (costeActual > presupuestoMaximo) {
            System.out.println("ESTADO FINANCIERO: [ALERTA] PRESUPUESTO EXCEDIDO");
        } else {
            System.out.println("ESTADO FINANCIERO: [OK] DENTRO DE PRESUPUESTO");
        }
        System.out.println("=========================================");
    }

    public String getNombreProyecto() { return nombreProyecto; }
    public double getPresupuestoMaximo() { return presupuestoMaximo; }
}
