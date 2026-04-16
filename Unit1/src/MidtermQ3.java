import edu.fcps.karel2.Display;

public class MidtermQ3 {
public static void main(String[] args) {
 Display.openWorld("maps/maze2.map");
 Display.setSize(10, 10);
 Display.setSpeed(8);
 Athelete pete= new Athelete(1, 6, Display.SOUTH,Display.INFINITY);  
while (!pete.nextToABeeper()) {
    if (pete.rightIsClear()) {
        pete.turnright();
    }
    if (pete.frontIsClear()) {
            pete.move();
        }
    if (!pete.frontIsClear() && !pete.rightIsClear()) {
        pete.turnLeft();   
        }
    }
}
}