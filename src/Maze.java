import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Maze
 */
public class Maze {
    private int[][] maze; 
    //estructura que guardaria los visitados
    public Maze(){
        System.out.println("este es el arreglo principal");
        this.maze = new int[][] {

            {0, 0, 1, 0, 0, 0},
            {1, 1, 0, 1, 0, 1},
            {0, 0, 0, 0, 0, 0},
            {0, 1, 1, 0, 1, 0},
            {0, 1, 1, 0, 0, 0},
            {0, 1, 1, 0, 1, 0},
        };
        System.out.println(" este es otro arreglo para pueda recorrer arriba, abajo, derecha, izquierda");
            this.maze = new int[][] {
            {0, 0, 0, 1, 0, 0},
            {1, 1, 0, 1, 0, 1},
            {0, 1, 0, 0, 0, 0},
            {0, 1, 1, 1, 1, 0},
            {0, 0, 0, 0, 0, 0},
            {0, 1, 1, 0, 1, 0},
        };
        
        //donde encontremos un cero * es el camino y el punto los 
        //backtracking elimina las visitadas 
        //celdas del camino: el path
        Celda inicio = new Celda(0,0);
        Celda fin = new Celda(3,3);

        List<Celda> camino = new ArrayList<>();
        Set<Celda> visitados = new HashSet<>();
        boolean encontrado = findPath(
            maze,inicio,fin,camino,visitados
        );
    
        if (encontrado) {
            System.out.println("\n Camino encontrado;");
            printMazeWithPath(camino);

            System.out.println("\nCeldas del camino:");
            System.out.println(camino);
        }else{
            System.out.println("\nNo existe un camino");
        }
    }

    private boolean findPath(int[][] maze, Celda actual, Celda fin, List<Celda> camino,Set<Celda> visitados){
        int fila = actual.getX();
        int columna = actual.getY();

        
        if (fila < 0 || fila >= maze.length ||
            columna < 0 || columna >= maze[0].length ||
            maze[fila][columna] == 1) {
            return false;
        }
        
        if (visitados.contains(actual)) {
            return false;

        }
      
        
        maze[fila][columna] = 1;
        camino.add(actual);

        if (actual.equals(fin)) {
            return true;
        }

        // este es el camino derecho
        Celda derecha = new Celda(fila, columna + 1);
        if (findPath(maze, derecha, fin, camino,visitados)) {
            return true;
        }
        //este es el recorrido para abajo
        Celda abajo = new Celda(fila + 1, columna); 
        if (findPath(maze, abajo, fin, camino,visitados)) {
            return true;
        }
           //este es el recorrido para izquierda
        Celda izquierda = new Celda(fila, columna - 1);
        if (findPath(maze, izquierda, fin, camino,visitados)) {
            return true;
        }
           //este es el recorrido para arriba
        Celda arriba = new Celda(fila - 1, columna); 
        if (findPath(maze, arriba, fin, camino,visitados)) {
            return true;
        }
        //este es la linea del backtraking
        maze[fila][columna] = 0;
     
        return false;
        
    }
    
    //se imprime la matriz recorriendo  fila y columnas
    //aqui deberia ser un set para que no se repita
    private void printMazeWithPath(List<Celda> camino) {
        for (int i = 0; i < maze.length; i++) {
            for (int j = 0; j < maze[0].length; j++) {
                Celda celdaActual = new Celda(i, j);
                if (camino.contains(celdaActual)) {
                    System.out.print(" * ");
                } else if(maze[i][j] == 1) {
                    System.out.print(" # ");
                }else{
                    System.out.print(".");
                }
            }
            System.out.println();
        }
    }
}
