import kareltherobot.*;
import java.util.Scanner;

public class Main implements Directions {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;

        // keep asking until input > 1
        do {
            System.out.print("What side length do you want for the diamond? Must be greater than 1: ");
            n = sc.nextInt();
        } while (n <= 1);

        sc.close();
        World.setDelay(1);

        int size = 2 * n - 1;           // world width and height based on diamond size
        World.setSize(size, size);
        World.setVisible(true);
        World.setDelay(1);

        // start at bottom middle 
        Robot r = new Robot(1, n, East, infinity); // spawns at n since its based of side length not width
        // For each row s (1 to size):
        // offset  = |s - n| --> absolute vertical distance from middle row
        // leftDist = (n - 1) - offset --> horizontal shift left from center column
        // len = size - (2 × offset) --> row length shrinks by 2 beepers per row away from middle
        for (int i = 1; i <= size; i++) {
            int offset  = Math.abs(i - n);       // distance from mid street, abs val incase negative
            int leftDist = n - 1 - offset;        // steps West from center to row start
            int len     = size - 2 * offset;     // beepers in this row

            // go to start of row
            turnAround(r);                       
            moveN(r, leftDist);
            turnAround(r);                     

            putRow(r, len);

            // return to center facing east
            turnAround(r);                     
            moveN(r, leftDist);
            turnAround(r);                       

            // move up one street
            if (i != size) {
                r.turnLeft();
                moveN(r, 1);
                rightTurn(r);                   
            }
        }
    }

    // helpers
    // putRow --> places 'count' beepers in a straight line
    // Loop i from 0 to (count - 1):
    //   Place a beeper
    //   Move forward if i < count - 1 --> total moves = (count - 1)
    private static void putRow(Robot r, int count) {
        for (int i = 0; i < count; i++) {
            r.putBeeper();
            if (i != count - 1) r.move();
        }
    }
    // moveN → moves robot forward exactly n steps (i from 0 to n-1)
    private static void moveN(Robot r, int n) { for (int i = 0; i < n; i++) r.move(); }
    private static void turnAround(Robot r) { r.turnLeft(); r.turnLeft(); }
    private static void rightTurn(Robot r) { r.turnLeft(); r.turnLeft(); r.turnLeft(); }
}
