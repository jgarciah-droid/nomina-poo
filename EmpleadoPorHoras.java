public class EmpleadoPorHoras extends Empleado {

    private int horas;
    private double tarifa;
    private boolean fondo;

    public EmpleadoPorHoras(String nombre, int horas, double tarifa, boolean fondo) {
        super(nombre, 0);

        if (horas < 0) {
            throw new IllegalArgumentException("Horas inválidas");
        }

        this.horas = horas;
        this.tarifa = tarifa;
        this.fondo = fondo;
    }

    @Override
    public double calcularSalarioBruto() {
        double salario;

        if (horas > 40) {
            salario = (40 * tarifa) + ((horas - 40) * tarifa * 1.5);
        } else {
            salario = horas * tarifa;
        }

        if (fondo) {
            salario -= salario * 0.02;
        }

        return salario;
    }
}
