public class Empleado{
    private String dni;
    private String nombre;
    private double salarioBase;
    private static int contadorEmpleados=0;

    public Empleado(String dni, String nombre, double salarioBase, int contadorEmpleados ){
        this.dni=dni;
        this.nombre=nombre;
        this.salarioBase=salarioBase;
        contadorEmpleados++;
    }

    public String getDni(){
        return dni;
    }
    public String getNombre(){
        return nombre;
    }
    public double getSalarioBase(){
        return salarioBase;
    }
    public static int getContadorEmpleados(){
        return contadorEmpleados;
    }

    public void setDni(String dni){
        if(dni== null || dni.trim().isEmpty()){
            System.out.println("El dni no puede ser nulo");
        }else{
            this.dni=dni;
        }
    }
    public void setNombre(String nombre){
        if(nombre == null || dni.trim().isEmpty()){
            System.out.println("El nulo no puede ser nulo");
        }else{
            this.nombre=nombre;
        }
    }
    public void setSalarioBase(double salarioBase){
         if (salarioBase <= 0) {
            this.salarioBase = 460; 
        } else {
            this.salarioBase = salarioBase;
        }
    }

    protected void mostrarInfo(){
        System.out.println("DNI: " + dni);
        System.out.println("Nombre: " + nombre);
        System.out.println("Salario Base: $" + salarioBase);
    }

    public void imprimirInfo(){
        System.out.println("DATOS DEL EMPLEADO");
        mostrarInfo();
        System.out.println("-----------------------");
    }
}