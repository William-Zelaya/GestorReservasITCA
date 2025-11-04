/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GestorAulas {
    private List<Aula> aulas;
    private Scanner scanner;

    public GestorAulas() {
        aulas = new ArrayList<>();
        scanner = new Scanner(System.in);
    }

    // Registrar nueva aula
    public void registrarAula() {
        System.out.print("Ingrese el nombre del aula: ");
        String nombre = scanner.nextLine();

        System.out.println("Seleccione el tipo de aula:");
        for (int i = 0; i < TipoAula.values().length; i++) {
            System.out.println((i + 1) + ". " + TipoAula.values()[i]);
        }
        int tipoIndex = scanner.nextInt();
        scanner.nextLine(); // limpiar buffer

        TipoAula tipo = TipoAula.values()[tipoIndex - 1];

        System.out.print("Ingrese la capacidad: ");
        int capacidad = scanner.nextInt();
        scanner.nextLine();

        Aula nueva = new Aula(nombre, tipo, capacidad);
        aulas.add(nueva);
        System.out.println("✅ Aula registrada correctamente.\n");
    }

    // Listar todas las aulas
    public void listarAulas() {
        if (aulas.isEmpty()) {
            System.out.println("⚠️ No hay aulas registradas.\n");
            return;
        }

        System.out.println("=== LISTA DE AULAS ===");
        aulas.forEach(a -> System.out.println(a));
        System.out.println();
    }

    // Modificar una aula
    public void modificarAula() {
        listarAulas();

        System.out.print("Ingrese el nombre del aula que desea modificar: ");
        String nombre = scanner.nextLine();

        Aula aula = buscarAulaPorNombre(nombre);
        if (aula == null) {
            System.out.println("❌ Aula no encontrada.\n");
            return;
        }

        System.out.print("Nuevo nombre (deje vacío si no desea cambiar): ");
        String nuevoNombre = scanner.nextLine();
        if (!nuevoNombre.isEmpty()) aula.setNombre(nuevoNombre);

        System.out.println("Seleccione nuevo tipo (o 0 para no cambiar):");
        for (int i = 0; i < TipoAula.values().length; i++) {
            System.out.println((i + 1) + ". " + TipoAula.values()[i]);
        }
        int tipoIndex = scanner.nextInt();
        scanner.nextLine();
        if (tipoIndex != 0) aula.setTipo(TipoAula.values()[tipoIndex - 1]);

        System.out.print("Nueva capacidad (0 si no cambia): ");
        int nuevaCapacidad = scanner.nextInt();
        scanner.nextLine();
        if (nuevaCapacidad > 0) aula.setCapacidad(nuevaCapacidad);

        System.out.println("✅ Aula modificada correctamente.\n");
    }

    // Buscar aula por nombre
    public Aula buscarAulaPorNombre(String nombre) {
        return aulas.stream()
                .filter(a -> a.getNombre().equalsIgnoreCase(nombre))
                .findFirst()
                .orElse(null);
    }

    public List<Aula> getAulas() {
        return aulas;
    }
}
