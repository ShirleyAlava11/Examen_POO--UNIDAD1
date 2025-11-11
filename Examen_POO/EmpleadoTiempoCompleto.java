public class EmpleadoTiempoCompleto extends Empleado{
    private double bonoAnual;

    public EmpleadoTiempoCompleto(String dni, String nombre, double salarioBase, int contadorEmpleados,double bonoAnual){
        super(dni, nombre, salarioBase, contadorEmpleados);
        this.bonoAnual=bonoAnual;
    }

    public double getBonoAnual(){
        return bonoAnual;
    }

    public void setBonoAnual(double bonoAnual){
         if (bonoAnual < 0) {
            System.out.println("El bono anual no puede ser negativos y ni nulos");
        } else {
            this.bonoAnual = bonoAnual;
        }
    }

    public void imprimirInfo(){
        System.out.println("DATOS DEL EMPLEADO");
        mostrarInfo();
        System.out.println("-----------------------");
        System.out.println("Bono Anual: $" + bonoAnual);
        System.out.println("Salario Total Anual: $" + (getSalarioBase()*12+bonoAnual));

    }

}
