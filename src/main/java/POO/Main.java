package POO;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Conexion conexion = new Conexion();
        conexion.crearTablas();
        //conexion.insertarDatosIniciales();
        Scanner scanner = new Scanner(System.in);
        InscripcionesPersonas inscripcionPersonas = new InscripcionesPersonas();

        CursosInscritos cursosInscritos = new CursosInscritos();
        CursosProfesores cursosProfesores = new CursosProfesores();

        while (true) {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Gestión de Personas");
            System.out.println("2. Gestión de Cursos");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");

            int opcionPrincipal = scanner.nextInt();
            scanner.nextLine();

            switch (opcionPrincipal) {
                case 1:
                    menuPersonas(scanner, inscripcionPersonas);
                    break;
                case 2:
                    // ✅ Se pasan ambos objetos al menú de cursos
                    menuCursos(scanner, cursosInscritos, cursosProfesores);
                    break;
                case 3:
                    System.out.println("Saliendo del sistema...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        }
    }

    private static void menuPersonas(Scanner scanner, InscripcionesPersonas inscripcionPersonas) {
        while (true) {
            System.out.println("\n--- GESTIÓN DE PERSONAS ---");
            System.out.println("1. Inscribir Persona");
            System.out.println("2. Actualizar Persona");
            System.out.println("3. Eliminar Persona");
            System.out.println("4. Mostrar Inscripciones");
            System.out.println("5. Volver al menú principal");
            System.out.print("Seleccione una opción: ");

            int opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Nombre: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Apellido: ");
                    String apellido = scanner.nextLine();
                    System.out.print("Email: ");
                    String email = scanner.nextLine();
                    System.out.print("Tipo (Estudiante/Profesor): ");
                    String tipo = scanner.nextLine();

                    inscripcionPersonas.inscribir(nombre, apellido, email, tipo);
                    break;
                case 2:
                    System.out.print("ID de la persona a actualizar: ");
                    int idActualizar = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Nuevo Nombre: ");
                    String nuevoNombre = scanner.nextLine();
                    System.out.print("Nuevo Apellido: ");
                    String nuevoApellido = scanner.nextLine();
                    System.out.print("Nuevo Email: ");
                    String nuevoEmail = scanner.nextLine();
                    System.out.print("Nuevo Tipo (Estudiante/Profesor): ");
                    String nuevoTipo = scanner.nextLine();

                    inscripcionPersonas.actualizar(idActualizar, nuevoNombre, nuevoApellido, nuevoEmail, nuevoTipo);
                    break;
                case 3:
                    System.out.print("ID de la persona a eliminar: ");
                    int idEliminar = scanner.nextInt();
                    scanner.nextLine();
                    inscripcionPersonas.eliminar(idEliminar);
                    break;
                case 4:
                    inscripcionPersonas.cargarDatos();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        }
    }

    private static void menuCursos(Scanner scanner, CursosInscritos cursosInscritos, CursosProfesores cursosProfesores) {
        while (true) {
            System.out.println("\n--- GESTIÓN DE CURSOS ---");
            System.out.println("1. Gestión de Inscripciones (Estudiantes)");
            System.out.println("2. Gestión de Asignaciones (Profesores)");
            System.out.println("3. Volver al menú principal");
            System.out.print("Seleccione una opción: ");

            int opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    menuInscripciones(scanner, cursosInscritos);
                    break;
                case 2:
                    menuAsignaciones(scanner, cursosProfesores);
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        }
    }

    private static void menuInscripciones(Scanner scanner, CursosInscritos cursosInscritos) {
        while (true) {
            System.out.println("\n--- INSCRIPCIONES DE ESTUDIANTES ---");
            System.out.println("1. Inscribir Estudiante en Curso");
            System.out.println("2. Mostrar Inscripciones en Cursos");
            System.out.println("3. Volver al menú de cursos");
            System.out.print("Seleccione una opción: ");

            int opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("ID del estudiante: ");
                    int estudianteId = scanner.nextInt();
                    System.out.print("ID del curso: ");
                    int cursoId = scanner.nextInt();
                    System.out.print("Año: ");
                    int anio = scanner.nextInt();
                    System.out.print("Semestre: ");
                    int semestre = scanner.nextInt();

                    // ✅ Se llama al método refactorizado en CursosInscritos
                    cursosInscritos.inscribir(estudianteId, cursoId, anio, semestre);
                    break;
                case 2:
                    cursosInscritos.cargarDatos();
                    System.out.println(cursosInscritos);
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        }
    }

    private static void menuAsignaciones(Scanner scanner, CursosProfesores cursosProfesores) {
        while (true) {
            System.out.println("\n--- ASIGNACIONES DE PROFESORES ---");
            System.out.println("1. Asignar Profesor a Curso");
            System.out.println("2. Mostrar Asignaciones");
            System.out.println("3. Volver al menú de cursos");
            System.out.print("Seleccione una opción: ");

            int opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("ID del curso: ");
                    int cursoId = scanner.nextInt();
                    System.out.print("ID del profesor: ");
                    int profesorId = scanner.nextInt();
                    System.out.print("Año: ");
                    int anio = scanner.nextInt();
                    System.out.print("Semestre: ");
                    int semestre = scanner.nextInt();

                    // ✅ Se llama al método refactorizado en CursosProfesores
                    cursosProfesores.inscribir(cursoId, profesorId, anio, semestre);
                    break;
                case 2:
                    cursosProfesores.cargarDatos();
                    System.out.println(cursosProfesores);
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        }
    }
}