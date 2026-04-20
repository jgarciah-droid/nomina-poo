public class Main {

    public static void main(String[] args) {

        Empleado e1 = new EmpleadoAsalariado("Juan", 2000000, 6);
        Empleado e2 = new EmpleadoPorHoras("Ana", 45, 20000, true);
        Empleado e3 = new EmpleadoComision("Carlos", 1500000, 25000000);
        Empleado e4 = new EmpleadoTemporal("Luis", 1200000);

        Empleado[] empleados = {e1, e2, e3, e4};

        for (Empleado e : empleados) {
            System.out.println("Empleado: " + e.getNombre());
            System.out.println("Salario Neto: " + e.calcularSalarioNeto());
            System.out.println("---------------------------");
        }
    }
}
