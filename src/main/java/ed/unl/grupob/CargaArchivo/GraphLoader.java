package ed.unl.grupob.CargaArchivo;

import ed.unl.grupob.model.Graph;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class GraphLoader {

    public static Graph loadFromFile(Path path) throws IOException {
        try (BufferedReader br = Files.newBufferedReader(path)) {
            String line;

            // Leer primera línea válida (n m)
            line = nextMeaningfulLine(br);
            if (line == null) throw new IOException("Archivo vacío: " + path);

            String[] first = line.trim().split("\\s+");
            if (first.length < 2) {
                throw new IOException("Primera línea inválida. Debe ser: n m");
            }

            int n = parseInt(first[0], "n");
            int m = parseInt(first[1], "m");

            Graph g = new Graph(n);

            int edgesRead = 0;
            while ((line = nextMeaningfulLine(br)) != null) {
                String[] parts = line.trim().split("\\s+");
                if (parts.length < 3) {
                    throw new IOException("Línea de arista inválida: '" + line + "'. Debe ser: u v w");
                }

                int u = parseInt(parts[0], "u");
                int v = parseInt(parts[1], "v");
                int w = parseInt(parts[2], "w");

                g.addDirectedEdge(u, v, w);
                edgesRead++;
            }

            // Validación suave (por si m no coincide exactamente)
            if (edgesRead != m) {
                System.out.println("[Aviso] En cabecera dice m=" + m + " pero se leyeron " + edgesRead + " aristas.");
            }

            return g;
        }
    }

    private static String nextMeaningfulLine(BufferedReader br) throws IOException {
        String line;
        while ((line = br.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) continue;
            if (line.startsWith("#")) continue;
            return line;
        }
        return null;
    }

    private static int parseInt(String s, String field) throws IOException {
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            throw new IOException("Valor inválido para " + field + ": '" + s + "'");
        }
    }
}
