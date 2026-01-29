package ed.unl.grupob.algoritmo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DijkstraResult {
    private final int source;
    private final int[] dist;
    private final int[] prev; // prev[v] = nodo anterior en el camino; -1 si no existe

    public DijkstraResult(int source, int[] dist, int[] prev) {
        this.source = source;
        this.dist = dist;
        this.prev = prev;
    }

    public int getSource() {
        return source;
    }

    public int[] getDist() {
        return dist;
    }

    public int[] getPrev() {
        return prev;
    }

    public List<Integer> buildPathTo(int target) {
        if (target < 0 || target >= dist.length) return Collections.emptyList();
        if (dist[target] == Integer.MAX_VALUE) return Collections.emptyList();

        List<Integer> path = new ArrayList<>();
        for (int at = target; at != -1; at = prev[at]) {
            path.add(at);
        }
        Collections.reverse(path);
        return path;
    }
}
