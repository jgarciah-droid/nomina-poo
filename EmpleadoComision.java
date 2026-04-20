public class EmpleadoComision extends Empleado {

    private double ventas;

    public EmpleadoComision(String nombre, double salarioBase, double ventas) {
        super(nombre, salarioBase);

        if (ventas < 0) {
            throw new IllegalArgumentException("Ventas inválidas");
        }

        this.ventas = ventas;
    }

    @Override
    public double calcularSalarioBruto() {
        double comision = ventas * 0.05;

        if (ventas > 20000000) {
            comision += ventas * 0.03;
        }

        return salarioBase + comision + 1000000;
    }
}