import javax.swing.JOptionPane;

import edu.fcps.karel2.Display;

public class test {
public static void main(String[] args) {
    String filename = JOptionPane.showInputDialog("What robot world?");
    Display.openWorld("maps/"+filename+".map");
    Display.setSize(10, 10);
    Display.setSpeed(10);
    Athelete karel=new Athelete(1,1,Display.NORTH,0 );
    int[] counterAry = new int[10];
    
    if(karel.nextToABeeper())
	  karel.pickBeeper();

	if(counterAry[0] == 0)                // tests for equality, i.e. "is equal to"
	{
	  karel.turnLeft();
	  karel.turnLeft();
	  karel.turnLeft(); 
	  karel.move();
	}
if(karel.nextToABeeper())
	  karel.pickBeeper();
	else
	  karel.putBeeper();
if(counterAry[0] != 0)                // tests for "is not equal to"  
	{
	  karel.turnLeft();
	  karel.move();
	}
	else
	{
	  karel.turnLeft();
	  karel.turnLeft();
	  karel.turnLeft();
	            //only happens if total == 0
	  karel.move();
	}
if(counterAry[0]< 0)
	{
	  karel.turnLeft();
	  karel.turnLeft();
	  karel.turnLeft();
	}
	else if(counterAry[0] > 0)
	  karel.turnLeft();
	else
	  karel.turnAround();
	karel.move();

    }
}