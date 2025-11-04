package gestores;

import java.io.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;
import modelos.*;

public class GestorReservas {
    private List<Reserva> reservas = new ArrayList<>();
    private GestorAulas gestorAulas;

    public GestorReservas(GestorAulas gestorAulas) {
        this.gestorAulas = gestorAulas;
    }

    // ===================== CREAR RESERVA =====================
    public void crearReservaInteractiva() {
        Scanner sc = new Scanner(System.in);

        System.out.println("\n=== Crear nueva reserva ===");

        System.out.print("Ingrese ID de la reserva: ");
        String id = sc.nextLine();

        System.out.print("Ingrese nombre del aula: ");
        String nombreAula = sc.nextLine();

        System.out.print("Ingrese nombre del responsable: ");
        String responsable = sc.nextLine();

        System.out.print("Ingrese fecha (YYYY-MM-DD): ");
        LocalDate fecha;
        try {
            fecha = LocalDate.parse(sc.nextLine());
        } catch (Exception e) {
            System.out.println("❌ Fecha inválida. Reserva cancelada.");
            return;
        }

        System.out.print("Ingrese hora de inicio (HH:MM): ");
        LocalTime inicio;
        try {
            inicio = LocalTime.parse(sc.nextLine());
        } catch (Exception e) {
            System.out.println("❌ Hora inválida. Reserva cancelada.");
            return;
        }

        System.out.print("Ingrese hora de fin (HH:MM): ");
        LocalTime fin;
        try {
            fin = LocalTime.parse(sc.nextLine());
        } catch (Exception e) {
            System.out.println("❌ Hora inválida. Reserva cancelada.");
            return;
        }

        Aula aula = new Aula(nombreAula, TipoAula.TEORIA, 30);
        Reserva reserva = new ReservaSimple(id, aula, responsable, fecha, inicio, fin);

        if (reserva.validar()) {
            reservas.add(reserva);
            System.out.println("✅ Reserva creada con éxito.");
        } else {
            System.out.println("❌ La reserva no es válida (verifique horario o datos).");
        }
    }

    // ===================== LISTAR =====================
    public void listarReservas() {
        if (reservas.isEmpty()) {
            System.out.println("📭 No hay reservas registradas.");
            return;
        }
        reservas.forEach(System.out::println);
    }

    // ===================== BUSCAR =====================
    public void buscarPorResponsableInteractivo() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese nombre del responsable a buscar: ");
        String q = sc.nextLine().toLowerCase();

        List<Reserva> resultados = reservas.stream()
                .filter(r -> r.getResponsable().toLowerCase().contains(q))
                .toList();

        if (resultados.isEmpty()) {
            System.out.println("❌ No se encontraron reservas.");
        } else {
            resultados.forEach(System.out::println);
        }
    }

    // ===================== MODIFICAR =====================
    public void modificarReservaInteractivo() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese ID de la reserva a modificar: ");
        String id = sc.nextLine();

        Reserva r = reservas.stream()
                .filter(res -> res.getId().equalsIgnoreCase(id))
                .findFirst()
                .orElse(null);

        if (r == null) {
            System.out.println("❌ No se encontró la reserva.");
            return;
        }

        System.out.print("Nueva hora de inicio (HH:MM): ");
        LocalTime inicio = LocalTime.parse(sc.nextLine());
        System.out.print("Nueva hora de fin (HH:MM): ");
        LocalTime fin = LocalTime.parse(sc.nextLine());

        r.cancelar(); // cancelamos la antigua
        Reserva nueva = new ReservaSimple(r.getId(), r.getAula(), r.getResponsable(), r.getFecha(), inicio, fin);
        reservas.add(nueva);
        System.out.println("✅ Reserva modificada correctamente.");
    }

    // ===================== CANCELAR =====================
    public void cancelarReservaInteractivo() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese ID de la reserva a cancelar: ");
        String id = sc.nextLine();

        Reserva r = reservas.stream()
                .filter(res -> res.getId().equalsIgnoreCase(id))
                .findFirst()
                .orElse(null);

        if (r == null) {
            System.out.println("❌ No se encontró la reserva.");
            return;
        }

        r.cancelar();
        System.out.println("🚫 Reserva cancelada con éxito.");
    }

    // ===================== GUARDAR CSV =====================
    public void guardarReservasCSV(String ruta) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ruta))) {
            for (Reserva r : reservas) {
                pw.printf("%s,%s,%s,%s,%s,%s%n",
                        r.getId(), r.getAula().getNombre(), r.getResponsable(),
                        r.getFecha(), r.getHoraInicio(), r.getHoraFin());
            }
            System.out.println("💾 Reservas guardadas en " + ruta);
        } catch (IOException e) {
            System.out.println("❌ Error al guardar: " + e.getMessage());
        }
    }

    // ===================== CARGAR CSV =====================
    public void cargarReservasCSV(String ruta) {
        reservas.clear();
        try (Scanner sc = new Scanner(new File(ruta))) {
            while (sc.hasNextLine()) {
                String[] p = sc.nextLine().split(",");
                if (p.length == 6) {
                    Aula aula = new Aula(p[1], TipoAula.TEORIA, 30);
                    Reserva r = new ReservaSimple(p[0], aula, p[2],
                            LocalDate.parse(p[3]),
                            LocalTime.parse(p[4]),
                            LocalTime.parse(p[5]));
                    reservas.add(r);
                }
            }
            System.out.println("📂 Reservas cargadas correctamente desde " + ruta);
        } catch (Exception e) {
            System.out.println("❌ Error al cargar: " + e.getMessage());
        }
    }

    // ===================== REPORTES =====================
    public List<Map.Entry<Aula, Integer>> top3AulasMasHoras() {
        Map<Aula, Integer> tiempoPorAula = new HashMap<>();
        for (Reserva r : reservas) {
            int minutos = (int) java.time.Duration.between(r.getHoraInicio(), r.getHoraFin()).toMinutes();
            tiempoPorAula.merge(r.getAula(), minutos, Integer::sum);
        }
        return tiempoPorAula.entrySet().stream()
                .sorted(Map.Entry.<Aula, Integer>comparingByValue().reversed())
                .limit(3)
                .toList();
    }

    public Map<TipoAula, Integer> ocupacionPorTipoAula() {
        Map<TipoAula, Integer> mapa = new HashMap<>();
        for (Reserva r : reservas) {
            int minutos = (int) java.time.Duration.between(r.getHoraInicio(), r.getHoraFin()).toMinutes();
            mapa.merge(r.getAula().getTipo(), minutos, Integer::sum);
        }
        return mapa;
    }

    public Map<String, Long> distribucionPorTipoReserva() {
        return reservas.stream()
                .collect(Collectors.groupingBy(r -> r.getClass().getSimpleName(), Collectors.counting()));
    }

    public void exportarTop3ATxt(String ruta) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ruta))) {
            pw.println("=== TOP 3 AULAS POR TIEMPO DE RESERVA ===");
            for (var e : top3AulasMasHoras()) {
                pw.printf("%s -> %d minutos%n", e.getKey().getNombre(), e.getValue());
            }
            System.out.println("📤 Archivo exportado: " + ruta);
        } catch (IOException e) {
            System.out.println("❌ Error al exportar: " + e.getMessage());
        }
    }

    public List<Reserva> listarOrdenado(String criterio, boolean asc) {
        Comparator<Reserva> comp = switch (criterio.toLowerCase()) {
            case "fecha" -> Comparator.comparing(Reserva::getFecha);
            case "aula" -> Comparator.comparing(r -> r.getAula().getNombre());
            case "responsable" -> Comparator.comparing(Reserva::getResponsable);
            default -> Comparator.comparing(Reserva::getId);
        };
        if (!asc) comp = comp.reversed();
        return reservas.stream().sorted(comp).toList();
    }
}
