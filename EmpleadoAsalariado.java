public class EmpleadoAsalariado extends Empleado {

    private int años;

    public EmpleadoAsalariado(String nombre, double salarioBase, int años) {
        super(nombre, salarioBase);
        this.años = años;
    }

    @Override
    public double calcularSalarioBruto() {
        double bono = (años > 5) ? salarioBase * 0.10 : 0;
        return salarioBase + bono + 1000000;
    }
}
