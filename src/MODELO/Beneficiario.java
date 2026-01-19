package MODELO;

public class Beneficiario extends Persona {

    private int cant_ayudas;

    public Beneficiario(int cant_ayudas, String documento, String nombre, String apellido, int edad, String direccion) {
        super(documento, nombre, apellido, edad, direccion);
        this.cant_ayudas = cant_ayudas;
    }

    public int getCant_ayudas() {
        return cant_ayudas;
    }

    public void setCant_ayudas(int cant_ayudas) {
        this.cant_ayudas = cant_ayudas;
    }

}
