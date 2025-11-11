public class EmpleadoMedioTiempo extends Empleado{
    private double pagoPorHora;
    private int horasTrabajadasMes;

    public EmpleadoMedioTiempo(String dni, String nombre, double salarioBase, int contadorEmpleados,double pagoPorHora ,int horasTrabajadasMes){
        super(dni, nombre, salarioBase, contadorEmpleados);
        this.pagoPorHora=pagoPorHora;
        this.horasTrabajadasMes=horasTrabajadasMes;
    }

    public double getPagoPorHora(){
        return pagoPorHora;
    }

    public int getHorasTrabajadasMes(){
        return horasTrabajadasMes;
    }

    public void setPagoPorHora(double pagoPorHora) {
        if (pagoPorHora <= 0) {
            System.out.println("El pago no pede ser cero y menos que sea negativo");
        } else {
            this.pagoPorHora = pagoPorHora;
        }
    }
    
    public void setHorasTrabajadasMes(int horasTrabajadasMes) {
        if (horasTrabajadasMes < 0) {
            this.horasTrabajadasMes = 0; 
        } else if (horasTrabajadasMes > 744) {
            this.horasTrabajadasMes = 744;
        } else {
            this.horasTrabajadasMes = horasTrabajadasMes;
        }
    }

    protected double calcularSalarioMensual() {
        return getSalarioBase() + (pagoPorHora * horasTrabajadasMes);
    }

     public void imprimirInfo(){
        System.out.println("DATOS DEL EMPLEADO");
        mostrarInfo();
        System.out.println("-----------------------");
        System.out.println("Pago por Hora: $" + pagoPorHora);
        System.out.println("Horas Trabajadas en el Mes: " + horasTrabajadasMes);
        System.out.println("Salario Mensual Total: $" + calcularSalarioMensual());

    }

}
