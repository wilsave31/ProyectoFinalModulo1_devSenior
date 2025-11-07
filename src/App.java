import java.util.Scanner;

public class App {

    static String nombre = "N/A";
    static double nota1 = -1, nota2 = -1, nota3 = -1; 

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        int opcion;

         do { 
            mostrarMenu();
            opcion = leerEntero(sc, "Ingrese su opción:");

            switch (opcion) {
                case 1:
                    registrarEstudiante(sc);
                    break;
            
                case 2:
                    mostrarDatosActuales();
                    break;
                
                case 3:
                    double promedio = calcularPromedio();
                    if (promedio >= 0) {
                        System.out.printf("Promedio: %.2f%n", promedio);
                    }
                    break;

                case 4:
                    mostrarResumen();
                    break;
                
                case 5:
                    limpiarDatos();
                    break;
                
                case 0:
                    System.out.println("Saliendo del programa ..... ");
                    break;
                default:
                    System.out.println("Opción no válida, intente de nuevo.");
                    break;
            }
           } while(opcion != 0);

           sc.close();
    }

    static void mostrarMenu(){
        System.out.println("\n--- Sistema de Registro de Estudiantes ---\n");
        System.out.println("1. Registrar datos de un estudiante");
        System.out.println("2. Mostrar datos del estudiante actual");
        System.out.println("3. Calcular promedio de notas");
        System.out.println("4. Mostrar resumen completo del estudiante");
        System.out.println("5. Limpiar datos del estudiante actual");
        System.out.println("0. Salir");
    }

    static int leerEntero(Scanner sc, String mensaje){
        int numero;
        while (true) {
            System.out.println(mensaje);
            String linea = sc.nextLine();
            try {
                numero = Integer.parseInt(linea.trim());
                return numero;
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Ingrese un número entero.");
            }
        }
    }

    static void registrarEstudiante(Scanner sc){
        // Si ya hay un estudiante registrado, preguntar si desea sobrescribir
        if (!nombre.equals("N/A")) {
            String respuesta;
            while (true) {
                System.out.println("Ya existe un estudiante registrado. ¿Desea sobrescribir los datos actuales? (s/n):");
                respuesta = sc.nextLine().trim().toLowerCase();
                if (respuesta.equals("s")) {
                    break; // continuar con registro
                } else if (respuesta.equals("n")) {
                    System.out.println("Registro cancelado.");
                    return;
                } else {
                    System.out.println("Respuesta no válida. Use 's' o 'n'.");
                }
            }
        }

        // Leer nombre y validarlo
        String entradaNombre;
        while (true) {
            System.out.println("Ingrese el nombre del estudiante:");
            entradaNombre = sc.nextLine();
            if (validarNombre(entradaNombre)) {
                nombre = entradaNombre.trim();
                break;
            } else {
                System.out.println("Nombre inválido. No puede estar vacío ni contener solo espacios.");
            }
        }

        // Leer las tres notas con validación
        nota1 = leerNota(sc, "Ingrese nota 1:");
        nota2 = leerNota(sc, "Ingrese nota 2:");
        nota3 = leerNota(sc, "Ingrese nota 3:");

        System.out.println("Datos del estudiante registrados correctamente.");
    }

    static double leerNota(Scanner sc, String mensaje){
        double nota;
        while (true) {
            System.out.println(mensaje);
            String linea = sc.nextLine().replace(",", ".").trim();
            try {
                nota = Double.parseDouble(linea);
                if (validarNota(nota)) {
                    return nota;
                } else {
                    System.out.println("Nota inválida. Debe estar entre 0 y 100.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Ingrese un número válido (ej: 85 o 75.5).");
            }
        }
    }

    static boolean validarNota(double nota){
        return nota >= 0 && nota <= 100;     
    }

    static boolean validarNombre(String n) {
        return n != null && n.trim().length() > 0;
    }

    static void mostrarDatosActuales() {
        if (nombre.equals("N/A")) {
            System.out.println("No hay datos de estudiante registrados actualmente.");
        } else {
            System.out.printf("Nombre: %s%n", nombre);
            System.out.printf("Nota 1: %.2f%n", nota1);
            System.out.printf("Nota 2: %.2f%n", nota2);
            System.out.printf("Nota 3: %.2f%n", nota3);
        }
    }

    static double calcularPromedio() {
        if (nombre.equals("N/A")) {
            System.out.println("No hay datos registrados. No se puede calcular el promedio.");
            return -1;
        }
        return (nota1 + nota2 + nota3) / 3.0;
    }

    static void mostrarResumen() {
        if (nombre.equals("N/A")) {
            System.out.println("No hay datos de estudiante registrados actualmente.");
            return;
        }
        double promedio = calcularPromedio();
        String estado = promedio >= 60.0 ? "Aprobado" : "Reprobado";

        System.out.println("\n--- Resumen del Estudiante ---");
        System.out.printf("Nombre: %s%n", nombre);
        System.out.printf("Nota 1: %.2f%n", nota1);
        System.out.printf("Nota 2: %.2f%n", nota2);
        System.out.printf("Nota 3: %.2f%n", nota3);
        System.out.printf("Promedio: %.2f%n", promedio);
        System.out.printf("Estado: %s%n", estado);
    }

    static void limpiarDatos() {
        nombre = "N/A";
        nota1 = nota2 = nota3 = -1;
        System.out.println("Los datos del estudiante actual han sido borrados exitosamente.");
    }
}