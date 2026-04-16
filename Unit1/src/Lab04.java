
import edu.fcps.karel2.Display;


public class Lab04 {

	public static void takeTheField(Athelete arg)
  {
	arg.move();
	arg.move();
	arg.move();
	arg.move();
	arg.turnright();
	arg.move();
	arg.move();
  }
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Display.openWorld("maps/arena.map");
        Display .setSize(10, 10);
        Display.setSpeed(10);
		Athelete athelete1= new Athelete();
		Athelete athelete2= new Athelete();
		Athelete athelete3= new Athelete();
		Athelete athelete4= new Athelete();
		Athelete athelete5= new Athelete();
		Athelete athelete6= new Athelete();
		Athelete coach= new Athelete(2, 7, Display.EAST,0); 
        takeTheField(athelete1);
        athelete1.turnLeft();
        athelete1.move();
        athelete1.turnright();
        athelete1.move();
        athelete1.turnright();
        takeTheField(athelete2);
        athelete2.move();
        athelete2.move();
        athelete2.turnright();
        takeTheField(athelete3);
            athelete3.move();
            athelete3.move();
            athelete3.move();
            athelete3.turnright();
        takeTheField(athelete4);
        athelete4.move();
        athelete4.move();
        athelete4.move();
        athelete4.move();
        athelete4.turnright();
        takeTheField(athelete5);
        athelete5.move();
        athelete5.move();
        athelete5.move();
        athelete5.move();
        athelete5.move();
        athelete5.turnLeft();
        athelete5.move();
        athelete5.turnAround();
        takeTheField(athelete6);
        athelete6.move();
        athelete6.move();
        athelete6.move();
        athelete6.turnLeft();
        athelete6.move();
        athelete6.move();
        athelete6.turnAround();

    }
        

}
