package MODELO;

public class Empleado extends Persona {

    private double salario;
    private String cargo, horario; //(8-5 pm) o (2-11 pm)

    public Empleado(double salario, String cargo, String horario, String documento, String nombre, String apellido, int edad, String direccion) {
        super(documento, nombre, apellido, edad, direccion);
        this.salario = salario;
        this.cargo = cargo;
        this.horario = horario;
    }

}
