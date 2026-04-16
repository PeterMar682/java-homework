import edu.fcps.karel2.Display;
import edu.fcps.karel2.Robot;


public class Lab02 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Display.openWorld("maps/maze.map");
        Display .setSize(8, 8);
        Display.setSpeed(10);
		Athelete Isa= new Athelete(1, 1, Display.NORTH, Display.INFINITY);

        Isa.putandmove();
        Isa.turnright();
        Isa.putandmove();
        Isa.turnright();
        Isa.putandmove();
        Isa.turnLeft();
        Isa.putandmove();
        Isa.turnLeft();
        Isa.putandmove();
        Isa.turnright();
        Isa.putandmove();
        Isa.putandmove();
        Isa.turnright();
        Isa.putandmove();
        Isa.turnLeft();
        Isa.putandmove();
        Isa.turnLeft();
        Isa.putandmove();
        Isa.putandmove();
        Isa.putandmove();
        Isa.putandmove();
        Isa.turnright();
        Isa.putandmove();
        Isa.putandmove();
      //test
	}

}
