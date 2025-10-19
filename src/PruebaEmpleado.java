public class PruebaEmpleado {
    public static void main(String[] args) {

        Empleado empleado1 = new Empleado("Carlos", "Gómez", 450);
        Empleado empleado2 = new Empleado("María", "López", 120);

        System.out.println("****Salario Mensual****");
        System.out.printf("%s %s: $%.2f%n", empleado1.getPrimerNombre(), empleado1.getApellidoPaterno(), empleado1.getSalarioMensual());
        System.out.printf("%s %s: $%.2f%n", empleado2.getPrimerNombre(), empleado2.getApellidoPaterno(), empleado2.getSalarioMensual());

        System.out.println("\n****Salarios Anuales Iniciales****");
        System.out.printf("%s %s: $%.2f%n", empleado1.getPrimerNombre(), empleado1.getApellidoPaterno(), empleado1.obtenerSalarioAnual());
        System.out.printf("%s %s: $%.2f%n", empleado2.getPrimerNombre(), empleado2.getApellidoPaterno(), empleado2.obtenerSalarioAnual());

        empleado1.aplicarAumento(10);
        empleado2.aplicarAumento(10);

        System.out.println("\n****Salarios Anuales Después del Aumento del 10%****");
        System.out.printf("%s %s: $%.2f%n", empleado1.getPrimerNombre(), empleado1.getApellidoPaterno(), empleado1.obtenerSalarioAnual());
        System.out.printf("%s %s: $%.2f%n", empleado2.getPrimerNombre(), empleado2.getApellidoPaterno(), empleado2.obtenerSalarioAnual());
    }
}
