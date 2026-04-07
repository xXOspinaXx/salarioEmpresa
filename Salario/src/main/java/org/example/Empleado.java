package org.example;

public abstract class Empleado {
    protected String nombre;
    protected String documento;
    protected int edad;
    protected float salarioBase;
    protected CategoriaEmpleado categoria;
    protected float descuentoSalud;
    protected float descuentoPension;

    public Empleado(String nombre, String documento, int edad, float salarioBase, CategoriaEmpleado categoria, float descuentoSalud, float descuentoPension) {

        this.nombre = nombre;
        this.documento = documento;
        this.edad = edad;
        this.salarioBase = salarioBase;
        this.categoria = categoria;
        this.descuentoSalud = descuentoSalud;
        this.descuentoPension = descuentoPension;
    }

    public abstract float calcularSalarioBruto();

    public float calcularBonificacionCategoria(){

        switch (categoria){
            case JUNIOR:
                return salarioBase * (float)0.05 ;
            case SEMI_SENIOR:
                return salarioBase * (float)0.10;
            case SENIOR:
                return salarioBase * (float)0.15;

            default:
                return 0;
        }

    }

    public float calcularDescuentos(){
        float bruto = calcularSalarioBruto();
        float salud = bruto * descuentoSalud / 100;
        float pension = bruto * descuentoPension / 100;

        return salud + pension;
    }
    public float salarioBruto(){

        return calcularSalarioBruto() - calcularDescuentos();
    }

}
