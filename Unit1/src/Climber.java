import edu.fcps.karel2.Display;
import edu.fcps.karel2.Robot;

    public class Climber extends Athelete {
        public Climber(){
	    super();
	  }
   public Climber(int x){
	    super(x, 1, Display.NORTH, 1);
  	  }
      public void turnright() {
       turnLeft();
       turnLeft();
       turnLeft();
   }
  public void climbUpRight() {
        turnLeft();
        move();
        move();
        turnright();
        move(); 
  	  }
    public void climbUpLeft() {
          turnright();
          move();
          move();
          turnLeft();
          move(); 
      	  }    
    public void climbDownRight() {
          move();
          turnright();
          move();
          move();
          turnLeft();
      	  }
    public void climbDownLeft() {
       move();
       turnLeft();
       move();
       move();
       turnright(); 
        }
    public void turnaround() {
        turnLeft();
        turnLeft();
    }
    }
