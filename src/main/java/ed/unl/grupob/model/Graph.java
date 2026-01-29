package ed.unl.grupob.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Graph {

    private final int n;
    private final List<List<Edge>> adj;

    public Graph(int n) {
        if (n <= 0) throw new IllegalArgumentException("n debe ser > 0");
        this.n = n;
        this.adj = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
    }

    public int size() {
        return n;
    }

    public void addDirectedEdge(int from, int to, int weight) {
        validateNode(from);
        validateNode(to);
        if (weight < 0) {
            throw new IllegalArgumentException("Dijkstra no permite pesos negativos. weight=" + weight);
        }
        adj.get(from).add(new Edge(to, weight));
    }

    public List<Edge> neighborsOf(int node) {
        validateNode(node);
        return Collections.unmodifiableList(adj.get(node));
    }

    private void validateNode(int node) {
        if (node < 0 || node >= n) {
            throw new IllegalArgumentException("Nodo fuera de rango interno: " + node);
        }
    }

    public void printAdjacency() {
        for (int i = 0; i < n; i++) {
            System.out.print("v(" + (i + 1) + ") -> ");

            if (adj.get(i).isEmpty()) {
                System.out.println("(ninguno)");
            } else {
                for (int j = 0; j < adj.get(i).size(); j++) {
                    Edge e = adj.get(i).get(j);
                    System.out.print("[" + (e.getTo() + 1) + "|w:" + e.getWeight() + "]");

                    if (j < adj.get(i).size() - 1) System.out.print(", ");
                }
                System.out.println();
            }
        }
    }

    public void printGraphVisual() {
        System.out.println("\n--- Representación Visual (Matriz de Adyacencia) ---");
        System.out.println("   Fila = Origen | Columna = Destino | Valor = Peso");

        System.out.print("      ");
        for (int i = 0; i < n; i++) {
            System.out.printf("[%2d] ", i + 1);
        }
        System.out.println();

        String[][] matrix = new String[n][n];

        for (String[] row : matrix) {
            java.util.Arrays.fill(row, " -- ");
        }

        for (int i = 0; i < n; i++) {
            for (Edge e : adj.get(i)) {
                matrix[i][e.getTo()] = String.format("%4d", e.getWeight());
            }
        }

        for (int i = 0; i < n; i++) {
            System.out.printf("[%2d] ", i + 1);
            for (int j = 0; j < n; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("----------------------------------------------------");
    }

    public void printMermaidCode() {
        System.out.println("\n--- Código para Mermaid (Copia y pega en mermaid.live) ---");
        System.out.println("graph TD;");
        for (int i = 0; i < n; i++) {
            for (Edge e : adj.get(i)) {
                int origen = i + 1;
                int destino = e.getTo() + 1;
                int peso = e.getWeight();

                System.out.println("    " + origen + "((" + origen + ")) -- " + peso + " --> " + destino + "((" + destino + "));");
            }
        }
        System.out.println("----------------------------------------------------------");
    }
}