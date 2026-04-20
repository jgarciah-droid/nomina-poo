public abstract class Empleado {

    protected String nombre;
    protected double salarioBase;

    public Empleado(String nombre, double salarioBase) {
        this.nombre = nombre;
        this.salarioBase = salarioBase;
    }

    public abstract double calcularSalarioBruto();

    public double calcularDeducciones(double salarioBruto) {
        double seguridad = salarioBruto * 0.04;
        double arl = salarioBruto * 0.01;
        return seguridad + arl;
    }

    public double calcularSalarioNeto() {
        double bruto = calcularSalarioBruto();
        double deducciones = calcularDeducciones(bruto);
        double neto = bruto - deducciones;

        return Math.max(neto, 0);
    }

    public String getNombre() {
        return nombre;
    }
}