import edu.fcps.karel2.Display;
import edu.fcps.karel2.Robot;


public class Athelete extends Robot {

	public Athelete() {
        super(1, 1, Display.NORTH, Display.INFINITY);
        // TODO Auto-generated constructor stub
    }
    public Athelete(int x, int y, int dir, int beep) {
        super(x, y, dir, beep);
        // TODO Auto-generated constructor stub
    }
    
    public void turnAround() {
        turnLeft();
        turnLeft();
    }
   public void turnright() {
       turnLeft();
       turnLeft();
       turnLeft();
   }
    public void putandmove() {
        putBeeper();
        move();
    }
}
