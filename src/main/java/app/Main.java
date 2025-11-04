/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;




import java.util.List;
import java.util.Map;
import java.util.Scanner;
import gestores.GestorReservas;
import modelos.Aula;
import modelos.GestorAulas;
import modelos.Reserva;
import modelos.TipoAula;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GestorAulas gestorAulas = new GestorAulas();
        GestorReservas gestorReservas = new GestorReservas(gestorAulas);

        int opcion;
        do {
            System.out.println("\n===== SISTEMA GESTOR DE RESERVAS DE AULAS ITCA =====");
            System.out.println("1. Gestión de Aulas");
            System.out.println("2. Gestión de Reservas");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");

            while (!sc.hasNextInt()) {
                System.out.println("⚠️ Ingrese un número válido.");
                sc.nextLine();
            }
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> menuAulas(sc, gestorAulas);
                case 2 -> menuReservas(sc, gestorReservas);
                case 3 -> System.out.println("\n👋 Saliendo del sistema... ¡Hasta pronto!");
                default -> System.out.println("❌ Opción no válida. Intente nuevamente.\n");
            }
        } while (opcion != 3);

        sc.close();
    }

    private static void menuAulas(Scanner sc, GestorAulas gestorAulas) {
        int opcion;
        do {
            System.out.println("\n===== 🏫 MENÚ GESTIÓN DE AULAS =====");
            System.out.println("1. Registrar Aula");
            System.out.println("2. Listar Aulas");
            System.out.println("3. Modificar Aula");
            System.out.println("4. Volver");
            System.out.print("Opción: ");
            opcion = Integer.parseInt(sc.nextLine());
            switch (opcion) {
                case 1 -> gestorAulas.registrarAula();
                case 2 -> gestorAulas.listarAulas();
                case 3 -> gestorAulas.modificarAula();
                case 4 -> System.out.println("🔙 Volviendo...");
                default -> System.out.println("❌ Opción inválida");
            }
        } while (opcion != 4);
    }

    private static void menuReservas(Scanner sc, GestorReservas gestorReservas) {
        int opcion;
        do {
            System.out.println("\n===== 📅 MENÚ GESTIÓN DE RESERVAS =====");
            System.out.println("1. Crear reserva");
            System.out.println("2. Listar reservas");
            System.out.println("3. Buscar por responsable");
            System.out.println("4. Modificar reserva");
            System.out.println("5. Cancelar reserva");
            System.out.println("6. Guardar reservas (CSV)");
            System.out.println("7. Cargar reservas (CSV)");
            System.out.println("8. Reportes (top3 / ocupación / distribución)");
            System.out.println("9. Exportar top3 a TXT");
            System.out.println("10. Listar ordenado");
            System.out.println("11. Volver");
            System.out.print("Opción: ");
            opcion = Integer.parseInt(sc.nextLine());
            switch (opcion) {
                case 1 -> gestorReservas.crearReservaInteractiva();
                case 2 -> gestorReservas.listarReservas();
                case 3 -> gestorReservas.buscarPorResponsableInteractivo();
                case 4 -> gestorReservas.modificarReservaInteractivo();
                case 5 -> gestorReservas.cancelarReservaInteractivo();
                case 6 -> {
                    System.out.print("Ruta archivo (ej: reservas.csv): ");
                    String ruta = sc.nextLine();
                    gestorReservas.guardarReservasCSV(ruta);
                }
                case 7 -> {
                    System.out.print("Ruta archivo (ej: reservas.csv): ");
                    String ruta = sc.nextLine();
                    gestorReservas.cargarReservasCSV(ruta);
                }
                case 8 -> {
                    System.out.println("\n--- Top 3 aulas por minutos reservados ---");
                    gestorReservas.top3AulasMasHoras().forEach(e -> System.out.printf("%s -> %d minutos%n", e.getKey().getNombre(), e.getValue()));
                    System.out.println("\n--- Ocupación por tipo de aula (minutos) ---");
                    gestorReservas.ocupacionPorTipoAula().forEach((k, v) -> System.out.printf("%s -> %d minutos%n", k, v));
                    System.out.println("\n--- Distribución por tipo de reserva (conteo) ---");
                    gestorReservas.distribucionPorTipoReserva().forEach((k, v) -> System.out.printf("%s -> %d%n", k, v));
                }
                case 9 -> {
                    System.out.print("Ruta export (ej: top3.txt): ");
                    String ruta = sc.nextLine();
                    gestorReservas.exportarTop3ATxt(ruta);
                }
                case 10 -> {
                    System.out.print("Criterio (fecha/aula/responsable): ");
                    String criterio = sc.nextLine();
                    System.out.print("Orden ascendente? (s/n): ");
                    boolean asc = sc.nextLine().trim().equalsIgnoreCase("s");
                    gestorReservas.listarOrdenado(criterio, asc).forEach(System.out::println);
                }
                case 11 -> System.out.println("🔙 Volviendo...");
                default -> System.out.println("❌ Opción inválida");
            }
        } while (opcion != 11);
    }
}
