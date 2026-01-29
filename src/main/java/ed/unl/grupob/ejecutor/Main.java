package ed.unl.grupob.ejecutor;

import ed.unl.grupob.CargaArchivo.GraphLoader;
import ed.unl.grupob.algoritmo.Dijkstra;
import ed.unl.grupob.algoritmo.DijkstraResult;
import ed.unl.grupob.model.Graph;

import java.io.File;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

public class Main {

    // Define la carpeta donde guardarás tus txt
    private static final String DATA_FOLDER = "data";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Taller 10: Dijkstra en Grafos Ponderados ===");

        while (true) {
            try {
                File selectedFile = seleccionarArchivo(sc);

                if (selectedFile == null) {
                    break;
                }

                Graph g = GraphLoader.loadFromFile(selectedFile.toPath());

                System.out.println("\n--- Grafo Cargado: " + selectedFile.getName() + " ---");
                g.printAdjacency();
                g.printGraphVisual();
                g.printMermaidCode();

                System.out.print("\nNodo origen (1.." + g.size() + "): "); // Cambiar mensaje 0..n por 1..n
                String sourceInput = sc.nextLine().trim();
                int sourceUsuario = Integer.parseInt(sourceInput);

                // VALIDACIÓN Y CONVERSIÓN
                if (sourceUsuario < 1 || sourceUsuario > g.size()) {
                    System.out.println("Error: El nodo debe estar entre 1 y " + g.size());
                    continue;
                }

                int sourceInterno = sourceUsuario - 1;

                DijkstraResult result = Dijkstra.run(g, sourceInterno);
                mostrarResultados(result, sourceInterno);

            } catch (Exception e) {
                System.out.println("\n[ERROR] Ocurrió un problema: " + e.getMessage());
                // e.printStackTrace(); // Descomentar para depurar
            }

            System.out.println("\nPresione ENTER para continuar...");
            sc.nextLine();
        }

        System.out.println("\nPrograma finalizado.");
        sc.close();
    }


    private static File seleccionarArchivo(Scanner sc) {
        File folder = new File(DATA_FOLDER);

        // Crear carpeta si no existe
        if (!folder.exists()) {
            folder.mkdir();
            System.out.println("[Aviso] Se ha creado la carpeta '" + DATA_FOLDER + "'. Coloca tus archivos .txt ahí.");
        }

        // Filtrar solo archivos .txt
        File[] files = folder.listFiles((dir, name) -> name.endsWith(".txt"));

        System.out.println("\n--- SELECCIÓN DE GRAFO ---");
        if (files != null && files.length > 0) {
            for (int i = 0; i < files.length; i++) {
                System.out.println((i + 1) + ". " + files[i].getName());
            }
        } else {
            System.out.println("(La carpeta '" + DATA_FOLDER + "' está vacía o no existe)");
        }

        System.out.println("M. Ingresar ruta manual");
        System.out.println("S. Salir");
        System.out.print("Elija una opción: ");

        String input = sc.nextLine().trim();

        if (input.equalsIgnoreCase("S")) return null; // Salir

        if (input.equalsIgnoreCase("M")) {
            System.out.print("Ingrese ruta completa: ");
            return new File(sc.nextLine().trim());
        }

        try {
            int index = Integer.parseInt(input) - 1;
            if (files != null && index >= 0 && index < files.length) {
                return files[index];
            } else {
                System.out.println("[!] Opción inválida.");
                return seleccionarArchivo(sc);
            }
        } catch (NumberFormatException e) {
            System.out.println("[!] Entrada no válida.");
            return seleccionarArchivo(sc);
        }
    }

    private static void mostrarResultados(DijkstraResult result, int source) {
        System.out.println("\n--- Resultados (distancias mínimas desde " + (source + 1) + ") ---");

        int[] dist = result.getDist();

        for (int v = 0; v < dist.length; v++) {
            String distanciaStr = (dist[v] == Integer.MAX_VALUE) ? "INF" : String.valueOf(dist[v]);
            System.out.printf("Nodo %d: %s%n", (v + 1), distanciaStr);
        }

        System.out.println("\n--- Caminos mínimos ---");
        for (int v = 0; v < dist.length; v++) {
            if (dist[v] == Integer.MAX_VALUE) {
                System.out.println("Camino a " + (v + 1) + ": (no existe)");
                continue;
            }

            List<Integer> path = result.buildPathTo(v);
            System.out.print("Camino a " + (v + 1) + ": ");

            for (int i = 0; i < path.size(); i++) {
                System.out.print((path.get(i) + 1));
                if (i < path.size() - 1) System.out.print(" -> ");
            }
            System.out.println();
        }
    }
}