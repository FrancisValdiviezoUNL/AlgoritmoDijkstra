package ed.unl.grupob.algoritmo;

import ed.unl.grupob.model.Edge;
import ed.unl.grupob.model.Graph;

import java.util.Arrays;
import java.util.PriorityQueue;

public class Dijkstra {

    private static class NodeDist implements Comparable<NodeDist> {
        int node;
        int dist;

        NodeDist(int node, int dist) {
            this.node = node;
            this.dist = dist;
        }

        @Override
        public int compareTo(NodeDist o) {
            return Integer.compare(this.dist, o.dist);
        }
    }

    public static DijkstraResult run(Graph g, int source) {
        int n = g.size();
        if (source < 0 || source >= n) {
            throw new IllegalArgumentException("source fuera de rango: " + source);
        }

        int[] dist = new int[n];
        int[] prev = new int[n];
        boolean[] visited = new boolean[n];

        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(prev, -1);

        dist[source] = 0;

        PriorityQueue<NodeDist> pq = new PriorityQueue<>();
        pq.add(new NodeDist(source, 0));

        while (!pq.isEmpty()) {
            NodeDist cur = pq.poll();
            int u = cur.node;

            // Si ya fue visitado, saltar (porque puede haber entradas viejas en la cola)
            if (visited[u]) continue;
            visited[u] = true;

            // Relajación de aristas
            for (Edge e : g.neighborsOf(u)) {
                int v = e.getTo();
                int w = e.getWeight();

                if (visited[v]) continue;
                if (dist[u] == Integer.MAX_VALUE) continue;

                int newDist = dist[u] + w;
                if (newDist < dist[v]) {
                    dist[v] = newDist;
                    prev[v] = u;
                    pq.add(new NodeDist(v, newDist));
                }
            }
        }

        return new DijkstraResult(source, dist, prev);
    }
}

