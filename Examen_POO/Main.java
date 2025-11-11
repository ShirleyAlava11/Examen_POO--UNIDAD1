import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        boolean salir = false;
        
        while (!salir) {
            mostrarMenu();
            int opcion = leerOpcionMenu();
            
            switch (opcion) {
                case 1:
                    registrarEmpleadoMedioTiempo();
                    break;
                case 2:
                    registrarEmpleadoTiempoCompleto();
                    break;
                case 3:
                    mostrarContadorEmpleados();
                    break;
                case 4:
                    salir = true;
                    System.out.println("\nGracias por usar el sistema. Hasta pronto.");
                    break;
                default:
                    System.out.println("\nOpcion invalida. Intente nuevamente.\n");
            }
        }
        
        scanner.close();
    }
    
    private static void mostrarMenu() {
        System.out.println("=== SISTEMA DE GESTION DE EMPLEADOS ===");
        System.out.println("1. Registrar Empleado Medio Tiempo");
        System.out.println("2. Registrar Empleado Tiempo Completo");
        System.out.println("3. Ver Total de Empleados Registrados");
        System.out.println("4. Salir");
        System.out.print("Seleccione una opcion: ");
    }
    
    private static int leerOpcionMenu() {
        try {
            int opcion = scanner.nextInt();
            scanner.nextLine();
            return opcion;
        } catch (InputMismatchException e) {
            scanner.nextLine();
            return -1;
        }
    }
    
    private static void registrarEmpleadoMedioTiempo() {
        System.out.println("\n=== REGISTRO DE EMPLEADO MEDIO TIEMPO ===");
        
        boolean registroExitoso = false;
        
        while (!registroExitoso) {
            try {
                System.out.print("Ingrese el DNI: ");
                String dni = scanner.nextLine();
                
                System.out.print("Ingrese el nombre: ");
                String nombre = scanner.nextLine();
                
                System.out.print("Ingrese el salario base: ");
                double salarioBase = scanner.nextDouble();
                
                System.out.print("Ingrese el pago por hora: ");
                double pagoPorHora = scanner.nextDouble();
                
                System.out.print("Ingrese las horas trabajadas en el mes: ");
                int horasTrabajadasMes = scanner.nextInt();
                scanner.nextLine();
                
                EmpleadoMedioTiempo empleado = new EmpleadoMedioTiempo(dni, nombre, salarioBase, horasTrabajadasMes, pagoPorHora, horasTrabajadasMes);
                
                System.out.println("\nEmpleado registrado exitosamente!\n");
                empleado.imprimirInfo();
                System.out.println();
                
                registroExitoso = true;
                
            } catch (InputMismatchException e) {
                System.out.println("\nError: Debe ingresar un numero valido.");
                System.out.println("Por favor, intente nuevamente.\n");
                scanner.nextLine();
            }
        }
    }
    
    private static void registrarEmpleadoTiempoCompleto() {
        System.out.println("\n=== REGISTRO DE EMPLEADO TIEMPO COMPLETO ===");
        
        boolean registroExitoso = false;
        
        while (!registroExitoso) {
            try {
                System.out.print("Ingrese el DNI: ");
                String dni = scanner.nextLine();
                
                System.out.print("Ingrese el nombre: ");
                String nombre = scanner.nextLine();
                
                System.out.print("Ingrese el salario base: ");
                double salarioBase = scanner.nextDouble();
                
                System.out.print("Ingrese el bono anual: ");
                double bonoAnual = scanner.nextDouble();
                scanner.nextLine();
                
                EmpleadoTiempoCompleto empleado = new EmpleadoTiempoCompleto(dni, nombre, salarioBase, 0, bonoAnual);
                
                System.out.println("\nEmpleado registrado exitosamente!\n");
                empleado.imprimirInfo();
                System.out.println();
                
                registroExitoso = true;
                
            } catch (InputMismatchException e) {
                System.out.println("\nError: Debe ingresar un numero valido.");
                System.out.println("Por favor, intente nuevamente.\n");
                scanner.nextLine();
            }
        }
    }
    
    private static void mostrarContadorEmpleados() {
        System.out.println("\nTotal de empleados registrados: " + Empleado.getContadorEmpleados());
        System.out.println();
    }
}