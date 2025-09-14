public class Main {
    public static void main(String[] args) {
        Graph graph = new Graph();

        graph.addVertex(1);
        graph.addVertex(2);
        graph.addVertex(3);
        graph.addVertex(4);

        graph.addEdge(1, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 4);

        System.out.println("Граф після додавання:");
        graph.printGraph();

        System.out.println("Чи існує вершина 3? " + graph.hasVertex(3));
        System.out.println("Чи існує ребро 1-2? " + graph.hasEdge(1, 2));

        graph.removeEdge(1, 2);
        graph.removeVertex(3);

        System.out.println("\nГраф після змін:");
        graph.printGraph();
    }
}
