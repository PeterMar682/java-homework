import edu.fcps.karel2.Display;

public class Racer extends Athelete {
     public Racer(int y) 
      {
        super(1, y, Display.EAST, Display.INFINITY);
      }
    public void jumpRight()
     {
    turnLeft();
    move();
    turnright();
    move();
    turnright();
    move();
    turnLeft();
     }
	public void jumpLeft()
	 {
    turnright();
    move();
    turnLeft();
    move();
    turnLeft();
    move();
    turnright();
    move();
	 }
   public void sprint(int n)
     {
       for(int k=1; k <= n; k++)
          move();
     }
    public void put(int n)
     { 
         for(int k=1; k <= n; k++)
             putBeeper();
     }
    public void pick(int n)
     {
        for(int k=1; k <= n; k++)
            pickBeeper();
     }
	public void shuttle(int spaces, 
					int beepers)
     {
        for(int k=1; k <=spaces; k++)
        {
            move();
        }
        for(int k=1; k <=beepers; k++)
        {
            pickBeeper();
        }
     }

	 } 